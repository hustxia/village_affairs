package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.TaskItemPageDTO;
import com.village_affairs.dto.TaskItemSaveDTO;
import com.village_affairs.service.TaskItemService;
import com.village_affairs.entity.TaskItem;
import com.village_affairs.vo.TaskItemVO;
import com.village_affairs.common.result.Result;
import com.village_affairs.common.exception.BusinessException;
import com.village_affairs.common.log.Log;
import org.springframework.jdbc.core.JdbcTemplate;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 任务明细 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "任务明细管理", description = "任务明细管理")
@RestController
@RequestMapping("/task_item")
public class TaskItemController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private TaskItemService taskItemService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询任务明细")
@PostMapping("/page")
public Result<Page<TaskItemVO>> page(@RequestBody TaskItemPageDTO dto) {
    Page<TaskItem> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<TaskItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TaskItem::getId);
    taskItemService.page(page, wrapper);
    Page<TaskItemVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<TaskItemVO> records = page.getRecords().stream()
            .map(e -> {
                TaskItemVO vo = new TaskItemVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "关联下拉选项（通用，按 ref_table 远程搜索）")
@GetMapping("/options")
public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                @RequestParam(value = "label", required = false) String label,
                                                @RequestParam(value = "keyword", required = false) String keyword) {
    if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
        throw new BusinessException(400, "非法关联表名");
    }
    String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
    String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
    String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
    // 无关键字是「列表页翻译 ID 为名称」，要一次拉够；有关键字是下拉搜索，20 条足够
    int limit = like == null ? 500 : 20;
    String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
            + " ORDER BY id DESC LIMIT " + limit;
    try {
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(sql)
                : jdbcTemplate.queryForList(sql, like));
    } catch (Exception e) {
        // 关联表没有 deleted 列（如关联表）时降级为不带软删条件
        String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(fallback)
                : jdbcTemplate.queryForList(fallback, like));
    }
}

@Operation(summary = "导出任务明细 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) TaskItemPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<TaskItem> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(TaskItem::getId);
    List<TaskItem> rows = taskItemService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("任务明细");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("任务");
        header.createCell(1).setCellValue("事项名称");
        header.createCell(2).setCellValue("内容");
        header.createCell(3).setCellValue("处理人");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("时间");
        header.createCell(6).setCellValue("时间");
        header.createCell(7).setCellValue("备注");
        header.createCell(8).setCellValue("来源");
        header.createCell(9).setCellValue("版本");
        int rowIndex = 1;
        for (TaskItem e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getTaskId()));
            row.createCell(1).setCellValue(cellText(e.getItemName()));
            row.createCell(2).setCellValue(cellText(e.getContent()));
            row.createCell(3).setCellValue(cellNum(e.getAssigneeId()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getDueTime()));
            row.createCell(6).setCellValue(cellText(e.getFinishTime()));
            row.createCell(7).setCellValue(cellText(e.getRemark()));
            row.createCell(8).setCellValue(cellText(e.getSource()));
            row.createCell(9).setCellValue(cellText(e.getVersion()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("任务明细.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询任务明细")
@GetMapping("/{id}")
public Result<TaskItemVO> getById(@PathVariable("id") Long id) {
    TaskItem entity = taskItemService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    TaskItemVO vo = new TaskItemVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增任务明细")
@Log(title = "任务明细", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody TaskItemSaveDTO dto) {
    TaskItem entity = new TaskItem();
    BeanUtils.copyProperties(dto, entity);
    taskItemService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改任务明细")
@Log(title = "任务明细", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody TaskItemSaveDTO dto) {
    TaskItem entity = new TaskItem();
    BeanUtils.copyProperties(dto, entity);
    taskItemService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除任务明细")
@Log(title = "任务明细", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    taskItemService.removeById(id);
    return Result.ok();
}
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}
