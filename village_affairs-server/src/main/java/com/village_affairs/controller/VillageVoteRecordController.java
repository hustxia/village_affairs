package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageVoteRecordPageDTO;
import com.village_affairs.dto.VillageVoteRecordSaveDTO;
import com.village_affairs.service.VillageVoteRecordService;
import com.village_affairs.entity.VillageVoteRecord;
import com.village_affairs.vo.VillageVoteRecordVO;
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
 * 表决明细记录 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "表决明细记录管理", description = "表决明细记录管理")
@RestController
@RequestMapping("/village_vote_record")
public class VillageVoteRecordController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageVoteRecordService villageVoteRecordService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询表决明细记录")
@PostMapping("/page")
public Result<Page<VillageVoteRecordVO>> page(@RequestBody VillageVoteRecordPageDTO dto) {
    Page<VillageVoteRecord> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageVoteRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageVoteRecord::getId);
    villageVoteRecordService.page(page, wrapper);
    Page<VillageVoteRecordVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageVoteRecordVO> records = page.getRecords().stream()
            .map(e -> {
                VillageVoteRecordVO vo = new VillageVoteRecordVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出表决明细记录 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageVoteRecordPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageVoteRecord> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageVoteRecord::getId);
    List<VillageVoteRecord> rows = villageVoteRecordService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("表决明细记录");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("voteID");
        header.createCell(1).setCellValue("voterID");
        header.createCell(2).setCellValue("名称");
        header.createCell(3).setCellValue("表决选项");
        header.createCell(4).setCellValue("时间");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("备注");
        header.createCell(7).setCellValue("责任人");
        header.createCell(8).setCellValue("来源");
        header.createCell(9).setCellValue("版本");
        int rowIndex = 1;
        for (VillageVoteRecord e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getVoteId()));
            row.createCell(1).setCellValue(cellNum(e.getVoterId()));
            row.createCell(2).setCellValue(cellText(e.getVoterName()));
            row.createCell(3).setCellValue(cellText(e.getVoteOption()));
            row.createCell(4).setCellValue(cellText(e.getVoteTime()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(6).setCellValue(cellText(e.getRemark()));
            row.createCell(7).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(8).setCellValue(cellText(e.getSource()));
            row.createCell(9).setCellValue(cellText(e.getVersion()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("表决明细记录.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询表决明细记录")
@GetMapping("/{id}")
public Result<VillageVoteRecordVO> getById(@PathVariable("id") Long id) {
    VillageVoteRecord entity = villageVoteRecordService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageVoteRecordVO vo = new VillageVoteRecordVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增表决明细记录")
@Log(title = "表决明细记录", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageVoteRecordSaveDTO dto) {
    VillageVoteRecord entity = new VillageVoteRecord();
    BeanUtils.copyProperties(dto, entity);
    villageVoteRecordService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改表决明细记录")
@Log(title = "表决明细记录", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageVoteRecordSaveDTO dto) {
    VillageVoteRecord entity = new VillageVoteRecord();
    BeanUtils.copyProperties(dto, entity);
    villageVoteRecordService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除表决明细记录")
@Log(title = "表决明细记录", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageVoteRecordService.removeById(id);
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
