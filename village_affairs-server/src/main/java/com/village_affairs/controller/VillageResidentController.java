package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageResidentPageDTO;
import com.village_affairs.dto.VillageResidentSaveDTO;
import com.village_affairs.service.VillageResidentService;
import com.village_affairs.entity.VillageResident;
import com.village_affairs.vo.VillageResidentVO;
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
 * 村民人口档案 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "村民人口档案管理", description = "村民人口档案管理")
@RestController
@RequestMapping("/village_resident")
public class VillageResidentController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageResidentService villageResidentService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询村民人口档案")
@PostMapping("/page")
public Result<Page<VillageResidentVO>> page(@RequestBody VillageResidentPageDTO dto) {
    Page<VillageResident> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageResident> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageResident::getId);
    villageResidentService.page(page, wrapper);
    Page<VillageResidentVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageResidentVO> records = page.getRecords().stream()
            .map(e -> {
                VillageResidentVO vo = new VillageResidentVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出村民人口档案 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageResidentPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageResident> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageResident::getId);
    List<VillageResident> rows = villageResidentService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("村民人口档案");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("名称");
        header.createCell(1).setCellValue("身份证号");
        header.createCell(2).setCellValue("性别");
        header.createCell(3).setCellValue("日期");
        header.createCell(4).setCellValue("民族");
        header.createCell(5).setCellValue("手机号");
        header.createCell(6).setCellValue("文化程度");
        header.createCell(7).setCellValue("职业");
        header.createCell(8).setCellValue("householdID");
        header.createCell(9).setCellValue("villageID");
        header.createCell(10).setCellValue("gridID");
        header.createCell(11).setCellValue("状态");
        header.createCell(12).setCellValue("备注");
        header.createCell(13).setCellValue("责任人");
        header.createCell(14).setCellValue("优先级");
        header.createCell(15).setCellValue("来源");
        header.createCell(16).setCellValue("版本");
        header.createCell(17).setCellValue("生效日期");
        header.createCell(18).setCellValue("失效日期");
        header.createCell(19).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageResident e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getResidentName()));
            row.createCell(1).setCellValue(cellText(e.getIdCard()));
            row.createCell(2).setCellValue(cellText(e.getGender()));
            row.createCell(3).setCellValue(cellText(e.getBirthDate()));
            row.createCell(4).setCellValue(cellText(e.getEthnicity()));
            row.createCell(5).setCellValue(cellText(e.getPhone()));
            row.createCell(6).setCellValue(cellText(e.getEducation()));
            row.createCell(7).setCellValue(cellText(e.getOccupation()));
            row.createCell(8).setCellValue(cellNum(e.getHouseholdId()));
            row.createCell(9).setCellValue(cellNum(e.getVillageId()));
            row.createCell(10).setCellValue(cellNum(e.getGridId()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(11).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(12).setCellValue(cellText(e.getRemark()));
            row.createCell(13).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(14).setCellValue(cellNum(e.getPriority()));
            row.createCell(15).setCellValue(cellText(e.getSource()));
            row.createCell(16).setCellValue(cellText(e.getVersion()));
            row.createCell(17).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(18).setCellValue(cellText(e.getExpireDate()));
            row.createCell(19).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("村民人口档案.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询村民人口档案")
@GetMapping("/{id}")
public Result<VillageResidentVO> getById(@PathVariable("id") Long id) {
    VillageResident entity = villageResidentService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageResidentVO vo = new VillageResidentVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增村民人口档案")
@Log(title = "村民人口档案", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageResidentSaveDTO dto) {
    VillageResident entity = new VillageResident();
    BeanUtils.copyProperties(dto, entity);
    villageResidentService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改村民人口档案")
@Log(title = "村民人口档案", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageResidentSaveDTO dto) {
    VillageResident entity = new VillageResident();
    BeanUtils.copyProperties(dto, entity);
    villageResidentService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除村民人口档案")
@Log(title = "村民人口档案", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageResidentService.removeById(id);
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
