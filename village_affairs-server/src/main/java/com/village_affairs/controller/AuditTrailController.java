package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.AuditTrailPageDTO;
import com.village_affairs.dto.AuditTrailSaveDTO;
import com.village_affairs.service.AuditTrailService;
import com.village_affairs.entity.AuditTrail;
import com.village_affairs.vo.AuditTrailVO;
import com.village_affairs.common.result.Result;
import com.village_affairs.common.log.Log;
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
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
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
 * 审计追踪 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "审计追踪管理", description = "审计追踪管理")
@RestController
@RequestMapping("/audit_trail")
public class AuditTrailController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AuditTrailService auditTrailService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询审计追踪")
@PostMapping("/page")
public Result<Page<AuditTrailVO>> page(@RequestBody AuditTrailPageDTO dto) {
    Page<AuditTrail> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AuditTrail> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AuditTrail::getId);
    auditTrailService.page(page, wrapper);
    Page<AuditTrailVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AuditTrailVO> records = page.getRecords().stream()
            .map(e -> {
                AuditTrailVO vo = new AuditTrailVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出审计追踪 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AuditTrailPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AuditTrail> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AuditTrail::getId);
    List<AuditTrail> rows = auditTrailService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("审计追踪");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("业务类型");
        header.createCell(1).setCellValue("业务");
        header.createCell(2).setCellValue("动作");
        header.createCell(3).setCellValue("操作人");
        header.createCell(4).setCellValue("名称");
        header.createCell(5).setCellValue("详情");
        header.createCell(6).setCellValue("IP地址");
        header.createCell(7).setCellValue("时间");
        header.createCell(8).setCellValue("备注");
        header.createCell(9).setCellValue("来源");
        header.createCell(10).setCellValue("版本");
        int rowIndex = 1;
        for (AuditTrail e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getBizType()));
            row.createCell(1).setCellValue(cellNum(e.getBizId()));
            row.createCell(2).setCellValue(cellText(e.getAction()));
            row.createCell(3).setCellValue(cellNum(e.getActorId()));
            row.createCell(4).setCellValue(cellText(e.getActorName()));
            row.createCell(5).setCellValue(cellText(e.getDetail()));
            row.createCell(6).setCellValue(cellText(e.getIp()));
            row.createCell(7).setCellValue(cellText(e.getActionTime()));
            row.createCell(8).setCellValue(cellText(e.getRemark()));
            row.createCell(9).setCellValue(cellText(e.getSource()));
            row.createCell(10).setCellValue(cellText(e.getVersion()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("审计追踪.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询审计追踪")
@GetMapping("/{id}")
public Result<AuditTrailVO> getById(@PathVariable("id") Long id) {
    AuditTrail entity = auditTrailService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AuditTrailVO vo = new AuditTrailVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增审计追踪")
@Log(title = "审计追踪", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody AuditTrailSaveDTO dto) {
    AuditTrail entity = new AuditTrail();
    BeanUtils.copyProperties(dto, entity);
    auditTrailService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改审计追踪")
@Log(title = "审计追踪", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody AuditTrailSaveDTO dto) {
    AuditTrail entity = new AuditTrail();
    BeanUtils.copyProperties(dto, entity);
    auditTrailService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除审计追踪")
@Log(title = "审计追踪", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    auditTrailService.removeById(id);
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
