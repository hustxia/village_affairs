package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageLandContractPageDTO;
import com.village_affairs.dto.VillageLandContractSaveDTO;
import com.village_affairs.service.VillageLandContractService;
import com.village_affairs.entity.VillageLandContract;
import com.village_affairs.vo.VillageLandContractVO;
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
 * 土地承包合同 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "土地承包合同管理", description = "土地承包合同管理")
@RestController
@RequestMapping("/village_land_contract")
public class VillageLandContractController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageLandContractService villageLandContractService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询土地承包合同")
@PostMapping("/page")
public Result<Page<VillageLandContractVO>> page(@RequestBody VillageLandContractPageDTO dto) {
    Page<VillageLandContract> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageLandContract> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageLandContract::getId);
    villageLandContractService.page(page, wrapper);
    Page<VillageLandContractVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageLandContractVO> records = page.getRecords().stream()
            .map(e -> {
                VillageLandContractVO vo = new VillageLandContractVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出土地承包合同 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageLandContractPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageLandContract> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageLandContract::getId);
    List<VillageLandContract> rows = villageLandContractService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("土地承包合同");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("单号");
        header.createCell(1).setCellValue("parcelID");
        header.createCell(2).setCellValue("承包方");
        header.createCell(3).setCellValue("contractorID");
        header.createCell(4).setCellValue("面积");
        header.createCell(5).setCellValue("开始时间");
        header.createCell(6).setCellValue("结束时间");
        header.createCell(7).setCellValue("金额");
        header.createCell(8).setCellValue("承包用途");
        header.createCell(9).setCellValue("日期");
        header.createCell(10).setCellValue("状态");
        header.createCell(11).setCellValue("备注");
        header.createCell(12).setCellValue("责任人");
        header.createCell(13).setCellValue("优先级");
        header.createCell(14).setCellValue("来源");
        header.createCell(15).setCellValue("版本");
        header.createCell(16).setCellValue("生效日期");
        header.createCell(17).setCellValue("失效日期");
        header.createCell(18).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageLandContract e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getContractNo()));
            row.createCell(1).setCellValue(cellNum(e.getParcelId()));
            row.createCell(2).setCellValue(cellText(e.getContractor()));
            row.createCell(3).setCellValue(cellNum(e.getContractorId()));
            row.createCell(4).setCellValue(cellNum(e.getArea()));
            row.createCell(5).setCellValue(cellText(e.getStart()));
            row.createCell(6).setCellValue(cellText(e.getEnd()));
            row.createCell(7).setCellValue(cellNum(e.getAmount()));
            row.createCell(8).setCellValue(cellText(e.getPurpose()));
            row.createCell(9).setCellValue(cellText(e.getSignDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(10).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(11).setCellValue(cellText(e.getRemark()));
            row.createCell(12).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(13).setCellValue(cellNum(e.getPriority()));
            row.createCell(14).setCellValue(cellText(e.getSource()));
            row.createCell(15).setCellValue(cellText(e.getVersion()));
            row.createCell(16).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(17).setCellValue(cellText(e.getExpireDate()));
            row.createCell(18).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("土地承包合同.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询土地承包合同")
@GetMapping("/{id}")
public Result<VillageLandContractVO> getById(@PathVariable("id") Long id) {
    VillageLandContract entity = villageLandContractService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageLandContractVO vo = new VillageLandContractVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增土地承包合同")
@Log(title = "土地承包合同", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageLandContractSaveDTO dto) {
    VillageLandContract entity = new VillageLandContract();
    BeanUtils.copyProperties(dto, entity);
    villageLandContractService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改土地承包合同")
@Log(title = "土地承包合同", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageLandContractSaveDTO dto) {
    VillageLandContract entity = new VillageLandContract();
    BeanUtils.copyProperties(dto, entity);
    villageLandContractService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除土地承包合同")
@Log(title = "土地承包合同", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageLandContractService.removeById(id);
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
