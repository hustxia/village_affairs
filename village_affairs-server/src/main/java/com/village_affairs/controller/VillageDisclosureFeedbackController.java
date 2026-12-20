package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageDisclosureFeedbackPageDTO;
import com.village_affairs.dto.VillageDisclosureFeedbackSaveDTO;
import com.village_affairs.service.VillageDisclosureFeedbackService;
import com.village_affairs.entity.VillageDisclosureFeedback;
import com.village_affairs.vo.VillageDisclosureFeedbackVO;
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
 * 公开意见反馈 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "公开意见反馈管理", description = "公开意见反馈管理")
@RestController
@RequestMapping("/village_disclosure_feedback")
public class VillageDisclosureFeedbackController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageDisclosureFeedbackService villageDisclosureFeedbackService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询公开意见反馈")
@PostMapping("/page")
public Result<Page<VillageDisclosureFeedbackVO>> page(@RequestBody VillageDisclosureFeedbackPageDTO dto) {
    Page<VillageDisclosureFeedback> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageDisclosureFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageDisclosureFeedback::getId);
    villageDisclosureFeedbackService.page(page, wrapper);
    Page<VillageDisclosureFeedbackVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageDisclosureFeedbackVO> records = page.getRecords().stream()
            .map(e -> {
                VillageDisclosureFeedbackVO vo = new VillageDisclosureFeedbackVO();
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

@Operation(summary = "导出公开意见反馈 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageDisclosureFeedbackPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageDisclosureFeedback> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageDisclosureFeedback::getId);
    List<VillageDisclosureFeedback> rows = villageDisclosureFeedbackService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("公开意见反馈");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("disclosureID");
        header.createCell(1).setCellValue("用户");
        header.createCell(2).setCellValue("内容");
        header.createCell(3).setCellValue("类型");
        header.createCell(4).setCellValue("回复");
        header.createCell(5).setCellValue("回复人");
        header.createCell(6).setCellValue("时间");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("备注");
        header.createCell(9).setCellValue("优先级");
        header.createCell(10).setCellValue("来源");
        header.createCell(11).setCellValue("版本");
        header.createCell(12).setCellValue("生效日期");
        header.createCell(13).setCellValue("失效日期");
        header.createCell(14).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageDisclosureFeedback e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getDisclosureId()));
            row.createCell(1).setCellValue(cellNum(e.getUserId()));
            row.createCell(2).setCellValue(cellText(e.getContent()));
            row.createCell(3).setCellValue(cellText(e.getType()));
            row.createCell(4).setCellValue(cellText(e.getReply()));
            row.createCell(5).setCellValue(cellText(e.getReplyBy()));
            row.createCell(6).setCellValue(cellText(e.getReplyTime()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(8).setCellValue(cellText(e.getRemark()));
            row.createCell(9).setCellValue(cellNum(e.getPriority()));
            row.createCell(10).setCellValue(cellText(e.getSource()));
            row.createCell(11).setCellValue(cellText(e.getVersion()));
            row.createCell(12).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(13).setCellValue(cellText(e.getExpireDate()));
            row.createCell(14).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("公开意见反馈.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询公开意见反馈")
@GetMapping("/{id}")
public Result<VillageDisclosureFeedbackVO> getById(@PathVariable("id") Long id) {
    VillageDisclosureFeedback entity = villageDisclosureFeedbackService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageDisclosureFeedbackVO vo = new VillageDisclosureFeedbackVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增公开意见反馈")
@Log(title = "公开意见反馈", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageDisclosureFeedbackSaveDTO dto) {
    VillageDisclosureFeedback entity = new VillageDisclosureFeedback();
    BeanUtils.copyProperties(dto, entity);
    villageDisclosureFeedbackService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改公开意见反馈")
@Log(title = "公开意见反馈", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageDisclosureFeedbackSaveDTO dto) {
    VillageDisclosureFeedback entity = new VillageDisclosureFeedback();
    BeanUtils.copyProperties(dto, entity);
    villageDisclosureFeedbackService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除公开意见反馈")
@Log(title = "公开意见反馈", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageDisclosureFeedbackService.removeById(id);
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
