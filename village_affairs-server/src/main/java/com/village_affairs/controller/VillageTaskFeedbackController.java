package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageTaskFeedbackPageDTO;
import com.village_affairs.dto.VillageTaskFeedbackSaveDTO;
import com.village_affairs.service.VillageTaskFeedbackService;
import com.village_affairs.entity.VillageTaskFeedback;
import com.village_affairs.vo.VillageTaskFeedbackVO;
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
 * 督办办理反馈 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "督办办理反馈管理", description = "督办办理反馈管理")
@RestController
@RequestMapping("/village_task_feedback")
public class VillageTaskFeedbackController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageTaskFeedbackService villageTaskFeedbackService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询督办办理反馈")
@PostMapping("/page")
public Result<Page<VillageTaskFeedbackVO>> page(@RequestBody VillageTaskFeedbackPageDTO dto) {
    Page<VillageTaskFeedback> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageTaskFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageTaskFeedback::getId);
    villageTaskFeedbackService.page(page, wrapper);
    Page<VillageTaskFeedbackVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageTaskFeedbackVO> records = page.getRecords().stream()
            .map(e -> {
                VillageTaskFeedbackVO vo = new VillageTaskFeedbackVO();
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

@Operation(summary = "导出督办办理反馈 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageTaskFeedbackPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageTaskFeedback> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageTaskFeedback::getId);
    List<VillageTaskFeedback> rows = villageTaskFeedbackService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("督办办理反馈");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("任务");
        header.createCell(1).setCellValue("用户");
        header.createCell(2).setCellValue("内容");
        header.createCell(3).setCellValue("文件路径");
        header.createCell(4).setCellValue("日期");
        header.createCell(5).setCellValue("处理结果");
        header.createCell(6).setCellValue("状态");
        header.createCell(7).setCellValue("备注");
        header.createCell(8).setCellValue("优先级");
        header.createCell(9).setCellValue("来源");
        header.createCell(10).setCellValue("版本");
        header.createCell(11).setCellValue("生效日期");
        header.createCell(12).setCellValue("失效日期");
        header.createCell(13).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageTaskFeedback e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getTaskId()));
            row.createCell(1).setCellValue(cellNum(e.getUserId()));
            row.createCell(2).setCellValue(cellText(e.getContent()));
            row.createCell(3).setCellValue(cellText(e.getFilePath()));
            row.createCell(4).setCellValue(cellText(e.getFeedbackDate()));
            row.createCell(5).setCellValue(cellText(e.getResult()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(6).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(7).setCellValue(cellText(e.getRemark()));
            row.createCell(8).setCellValue(cellNum(e.getPriority()));
            row.createCell(9).setCellValue(cellText(e.getSource()));
            row.createCell(10).setCellValue(cellText(e.getVersion()));
            row.createCell(11).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(12).setCellValue(cellText(e.getExpireDate()));
            row.createCell(13).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("督办办理反馈.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询督办办理反馈")
@GetMapping("/{id}")
public Result<VillageTaskFeedbackVO> getById(@PathVariable("id") Long id) {
    VillageTaskFeedback entity = villageTaskFeedbackService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageTaskFeedbackVO vo = new VillageTaskFeedbackVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增督办办理反馈")
@Log(title = "督办办理反馈", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageTaskFeedbackSaveDTO dto) {
    VillageTaskFeedback entity = new VillageTaskFeedback();
    BeanUtils.copyProperties(dto, entity);
    villageTaskFeedbackService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改督办办理反馈")
@Log(title = "督办办理反馈", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageTaskFeedbackSaveDTO dto) {
    VillageTaskFeedback entity = new VillageTaskFeedback();
    BeanUtils.copyProperties(dto, entity);
    villageTaskFeedbackService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除督办办理反馈")
@Log(title = "督办办理反馈", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageTaskFeedbackService.removeById(id);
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
