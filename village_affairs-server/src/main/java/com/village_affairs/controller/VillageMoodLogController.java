package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageMoodLogPageDTO;
import com.village_affairs.dto.VillageMoodLogSaveDTO;
import com.village_affairs.service.VillageMoodLogService;
import com.village_affairs.entity.VillageMoodLog;
import com.village_affairs.vo.VillageMoodLogVO;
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
 * 民情日志记录 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "民情日志记录管理", description = "民情日志记录管理")
@RestController
@RequestMapping("/village_mood_log")
public class VillageMoodLogController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageMoodLogService villageMoodLogService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询民情日志记录")
@PostMapping("/page")
public Result<Page<VillageMoodLogVO>> page(@RequestBody VillageMoodLogPageDTO dto) {
    Page<VillageMoodLog> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageMoodLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageMoodLog::getId);
    villageMoodLogService.page(page, wrapper);
    Page<VillageMoodLogVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageMoodLogVO> records = page.getRecords().stream()
            .map(e -> {
                VillageMoodLogVO vo = new VillageMoodLogVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出民情日志记录 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageMoodLogPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageMoodLog> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageMoodLog::getId);
    List<VillageMoodLog> rows = villageMoodLogService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("民情日志记录");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("民情");
        header.createCell(1).setCellValue("residentID");
        header.createCell(2).setCellValue("类型");
        header.createCell(3).setCellValue("内容");
        header.createCell(4).setCellValue("位置");
        header.createCell(5).setCellValue("级别");
        header.createCell(6).setCellValue("reporterID");
        header.createCell(7).setCellValue("办理状态");
        header.createCell(8).setCellValue("处理结果");
        header.createCell(9).setCellValue("状态");
        header.createCell(10).setCellValue("备注");
        header.createCell(11).setCellValue("责任人");
        header.createCell(12).setCellValue("来源");
        header.createCell(13).setCellValue("版本");
        int rowIndex = 1;
        for (VillageMoodLog e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getLogNo()));
            row.createCell(1).setCellValue(cellNum(e.getResidentId()));
            row.createCell(2).setCellValue(cellText(e.getType()));
            row.createCell(3).setCellValue(cellText(e.getContent()));
            row.createCell(4).setCellValue(cellText(e.getLocation()));
            row.createCell(5).setCellValue(cellNum(e.getLevel()));
            row.createCell(6).setCellValue(cellNum(e.getReporterId()));
            row.createCell(7).setCellValue(cellText(e.getHandleStatus()));
            row.createCell(8).setCellValue(cellText(e.getResult()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(9).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(10).setCellValue(cellText(e.getRemark()));
            row.createCell(11).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(12).setCellValue(cellText(e.getSource()));
            row.createCell(13).setCellValue(cellText(e.getVersion()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("民情日志记录.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询民情日志记录")
@GetMapping("/{id}")
public Result<VillageMoodLogVO> getById(@PathVariable("id") Long id) {
    VillageMoodLog entity = villageMoodLogService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageMoodLogVO vo = new VillageMoodLogVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增民情日志记录")
@Log(title = "民情日志记录", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageMoodLogSaveDTO dto) {
    VillageMoodLog entity = new VillageMoodLog();
    BeanUtils.copyProperties(dto, entity);
    villageMoodLogService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改民情日志记录")
@Log(title = "民情日志记录", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageMoodLogSaveDTO dto) {
    VillageMoodLog entity = new VillageMoodLog();
    BeanUtils.copyProperties(dto, entity);
    villageMoodLogService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除民情日志记录")
@Log(title = "民情日志记录", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageMoodLogService.removeById(id);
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
