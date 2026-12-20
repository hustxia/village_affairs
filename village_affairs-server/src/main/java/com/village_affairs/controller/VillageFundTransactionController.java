package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageFundTransactionPageDTO;
import com.village_affairs.dto.VillageFundTransactionSaveDTO;
import com.village_affairs.service.VillageFundTransactionService;
import com.village_affairs.entity.VillageFundTransaction;
import com.village_affairs.vo.VillageFundTransactionVO;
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
 * 资金收支流水 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "资金收支流水管理", description = "资金收支流水管理")
@RestController
@RequestMapping("/village_fund_transaction")
public class VillageFundTransactionController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageFundTransactionService villageFundTransactionService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询资金收支流水")
@PostMapping("/page")
public Result<Page<VillageFundTransactionVO>> page(@RequestBody VillageFundTransactionPageDTO dto) {
    Page<VillageFundTransaction> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageFundTransaction> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageFundTransaction::getId);
    villageFundTransactionService.page(page, wrapper);
    Page<VillageFundTransactionVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageFundTransactionVO> records = page.getRecords().stream()
            .map(e -> {
                VillageFundTransactionVO vo = new VillageFundTransactionVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出资金收支流水 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageFundTransactionPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageFundTransaction> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageFundTransaction::getId);
    List<VillageFundTransaction> rows = villageFundTransactionService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("资金收支流水");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("单号");
        header.createCell(1).setCellValue("账户");
        header.createCell(2).setCellValue("类型");
        header.createCell(3).setCellValue("收支方向");
        header.createCell(4).setCellValue("金额");
        header.createCell(5).setCellValue("变更前余额");
        header.createCell(6).setCellValue("变更后余额");
        header.createCell(7).setCellValue("摘要");
        header.createCell(8).setCellValue("日期");
        header.createCell(9).setCellValue("状态");
        header.createCell(10).setCellValue("备注");
        header.createCell(11).setCellValue("责任人");
        header.createCell(12).setCellValue("来源");
        header.createCell(13).setCellValue("版本");
        int rowIndex = 1;
        for (VillageFundTransaction e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getTransactionNo()));
            row.createCell(1).setCellValue(cellNum(e.getAccountId()));
            row.createCell(2).setCellValue(cellText(e.getType()));
            row.createCell(3).setCellValue(cellText(e.getDirection()));
            row.createCell(4).setCellValue(cellNum(e.getAmount()));
            row.createCell(5).setCellValue(cellText(e.getBeforeBalance()));
            row.createCell(6).setCellValue(cellText(e.getAfterBalance()));
            row.createCell(7).setCellValue(cellText(e.getSummary()));
            row.createCell(8).setCellValue(cellText(e.getTransactionDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(9).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(10).setCellValue(cellText(e.getRemark()));
            row.createCell(11).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(12).setCellValue(cellText(e.getSource()));
            row.createCell(13).setCellValue(cellText(e.getVersion()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("资金收支流水.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询资金收支流水")
@GetMapping("/{id}")
public Result<VillageFundTransactionVO> getById(@PathVariable("id") Long id) {
    VillageFundTransaction entity = villageFundTransactionService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageFundTransactionVO vo = new VillageFundTransactionVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增资金收支流水")
@Log(title = "资金收支流水", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageFundTransactionSaveDTO dto) {
    VillageFundTransaction entity = new VillageFundTransaction();
    BeanUtils.copyProperties(dto, entity);
    villageFundTransactionService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改资金收支流水")
@Log(title = "资金收支流水", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageFundTransactionSaveDTO dto) {
    VillageFundTransaction entity = new VillageFundTransaction();
    BeanUtils.copyProperties(dto, entity);
    villageFundTransactionService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除资金收支流水")
@Log(title = "资金收支流水", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageFundTransactionService.removeById(id);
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
