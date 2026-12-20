package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageServiceMaterialPageDTO;
import com.village_affairs.dto.VillageServiceMaterialSaveDTO;
import com.village_affairs.service.VillageServiceMaterialService;
import com.village_affairs.entity.VillageServiceMaterial;
import com.village_affairs.vo.VillageServiceMaterialVO;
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
 * 办事申报材料 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "办事申报材料管理", description = "办事申报材料管理")
@RestController
@RequestMapping("/village_service_material")
public class VillageServiceMaterialController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageServiceMaterialService villageServiceMaterialService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询办事申报材料")
@PostMapping("/page")
public Result<Page<VillageServiceMaterialVO>> page(@RequestBody VillageServiceMaterialPageDTO dto) {
    Page<VillageServiceMaterial> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageServiceMaterial> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageServiceMaterial::getId);
    villageServiceMaterialService.page(page, wrapper);
    Page<VillageServiceMaterialVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageServiceMaterialVO> records = page.getRecords().stream()
            .map(e -> {
                VillageServiceMaterialVO vo = new VillageServiceMaterialVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出办事申报材料 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageServiceMaterialPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageServiceMaterial> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageServiceMaterial::getId);
    List<VillageServiceMaterial> rows = villageServiceMaterialService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("办事申报材料");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("applyID");
        header.createCell(1).setCellValue("名称");
        header.createCell(2).setCellValue("文件路径");
        header.createCell(3).setCellValue("文件类型");
        header.createCell(4).setCellValue("是否必需");
        header.createCell(5).setCellValue("日期");
        header.createCell(6).setCellValue("评审人");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("备注");
        header.createCell(9).setCellValue("优先级");
        header.createCell(10).setCellValue("来源");
        header.createCell(11).setCellValue("版本");
        header.createCell(12).setCellValue("生效日期");
        header.createCell(13).setCellValue("失效日期");
        header.createCell(14).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageServiceMaterial e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getApplyId()));
            row.createCell(1).setCellValue(cellText(e.getMaterialName()));
            row.createCell(2).setCellValue(cellText(e.getFilePath()));
            row.createCell(3).setCellValue(cellText(e.getFileType()));
            row.createCell(4).setCellValue(cellNum(e.getIsRequired()));
            row.createCell(5).setCellValue(cellText(e.getSubmitDate()));
            row.createCell(6).setCellValue(cellNum(e.getReviewerId()));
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
        String fileName = URLEncoder.encode("办事申报材料.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询办事申报材料")
@GetMapping("/{id}")
public Result<VillageServiceMaterialVO> getById(@PathVariable("id") Long id) {
    VillageServiceMaterial entity = villageServiceMaterialService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageServiceMaterialVO vo = new VillageServiceMaterialVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增办事申报材料")
@Log(title = "办事申报材料", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageServiceMaterialSaveDTO dto) {
    VillageServiceMaterial entity = new VillageServiceMaterial();
    BeanUtils.copyProperties(dto, entity);
    villageServiceMaterialService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改办事申报材料")
@Log(title = "办事申报材料", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageServiceMaterialSaveDTO dto) {
    VillageServiceMaterial entity = new VillageServiceMaterial();
    BeanUtils.copyProperties(dto, entity);
    villageServiceMaterialService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除办事申报材料")
@Log(title = "办事申报材料", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageServiceMaterialService.removeById(id);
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
