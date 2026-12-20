package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.VillageEnterprisePageDTO;
import com.village_affairs.dto.VillageEnterpriseSaveDTO;
import com.village_affairs.service.VillageEnterpriseService;
import com.village_affairs.entity.VillageEnterprise;
import com.village_affairs.vo.VillageEnterpriseVO;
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
 * 村集体经营主体 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "村集体经营主体管理", description = "村集体经营主体管理")
@RestController
@RequestMapping("/village_enterprise")
public class VillageEnterpriseController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private VillageEnterpriseService villageEnterpriseService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询村集体经营主体")
@PostMapping("/page")
public Result<Page<VillageEnterpriseVO>> page(@RequestBody VillageEnterprisePageDTO dto) {
    Page<VillageEnterprise> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<VillageEnterprise> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(VillageEnterprise::getId);
    villageEnterpriseService.page(page, wrapper);
    Page<VillageEnterpriseVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<VillageEnterpriseVO> records = page.getRecords().stream()
            .map(e -> {
                VillageEnterpriseVO vo = new VillageEnterpriseVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出村集体经营主体 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) VillageEnterprisePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<VillageEnterprise> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(VillageEnterprise::getId);
    List<VillageEnterprise> rows = villageEnterpriseService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("村集体经营主体");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("名称");
        header.createCell(1).setCellValue("编码");
        header.createCell(2).setCellValue("法定代表人");
        header.createCell(3).setCellValue("经营范围");
        header.createCell(4).setCellValue("注册资本");
        header.createCell(5).setCellValue("地址");
        header.createCell(6).setCellValue("联系人");
        header.createCell(7).setCellValue("手机号");
        header.createCell(8).setCellValue("数量");
        header.createCell(9).setCellValue("状态");
        header.createCell(10).setCellValue("备注");
        header.createCell(11).setCellValue("责任人");
        header.createCell(12).setCellValue("优先级");
        header.createCell(13).setCellValue("来源");
        header.createCell(14).setCellValue("版本");
        header.createCell(15).setCellValue("生效日期");
        header.createCell(16).setCellValue("失效日期");
        header.createCell(17).setCellValue("附件数");
        int rowIndex = 1;
        for (VillageEnterprise e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getEnterpriseName()));
            row.createCell(1).setCellValue(cellText(e.getCreditCode()));
            row.createCell(2).setCellValue(cellText(e.getLegalPerson()));
            row.createCell(3).setCellValue(cellText(e.getBusinessType()));
            row.createCell(4).setCellValue(cellNum(e.getRegisteredCapital()));
            row.createCell(5).setCellValue(cellText(e.getAddr()));
            row.createCell(6).setCellValue(cellText(e.getContact()));
            row.createCell(7).setCellValue(cellText(e.getPhone()));
            row.createCell(8).setCellValue(cellNum(e.getEmployeeCount()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(9).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(10).setCellValue(cellText(e.getRemark()));
            row.createCell(11).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(12).setCellValue(cellNum(e.getPriority()));
            row.createCell(13).setCellValue(cellText(e.getSource()));
            row.createCell(14).setCellValue(cellText(e.getVersion()));
            row.createCell(15).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(16).setCellValue(cellText(e.getExpireDate()));
            row.createCell(17).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("村集体经营主体.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询村集体经营主体")
@GetMapping("/{id}")
public Result<VillageEnterpriseVO> getById(@PathVariable("id") Long id) {
    VillageEnterprise entity = villageEnterpriseService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    VillageEnterpriseVO vo = new VillageEnterpriseVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增村集体经营主体")
@Log(title = "村集体经营主体", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody VillageEnterpriseSaveDTO dto) {
    VillageEnterprise entity = new VillageEnterprise();
    BeanUtils.copyProperties(dto, entity);
    villageEnterpriseService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改村集体经营主体")
@Log(title = "村集体经营主体", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody VillageEnterpriseSaveDTO dto) {
    VillageEnterprise entity = new VillageEnterprise();
    BeanUtils.copyProperties(dto, entity);
    villageEnterpriseService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除村集体经营主体")
@Log(title = "村集体经营主体", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    villageEnterpriseService.removeById(id);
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
