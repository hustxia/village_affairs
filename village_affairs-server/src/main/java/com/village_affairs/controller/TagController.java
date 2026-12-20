package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.TagPageDTO;
import com.village_affairs.dto.TagSaveDTO;
import com.village_affairs.service.TagService;
import com.village_affairs.entity.Tag;
import com.village_affairs.vo.TagVO;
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
 * 标签管理 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "标签管理管理", description = "标签管理管理")
@RestController
@RequestMapping("/tag")
public class TagController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private TagService tagService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询标签管理")
@PostMapping("/page")
public Result<Page<TagVO>> page(@RequestBody TagPageDTO dto) {
    Page<Tag> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Tag::getId);
    tagService.page(page, wrapper);
    Page<TagVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<TagVO> records = page.getRecords().stream()
            .map(e -> {
                TagVO vo = new TagVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出标签管理 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) TagPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Tag::getId);
    List<Tag> rows = tagService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("标签管理");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("名称");
        header.createCell(1).setCellValue("类型");
        header.createCell(2).setCellValue("颜色");
        header.createCell(3).setCellValue("排序");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("备注");
        header.createCell(6).setCellValue("责任人");
        header.createCell(7).setCellValue("优先级");
        header.createCell(8).setCellValue("来源");
        header.createCell(9).setCellValue("版本");
        header.createCell(10).setCellValue("生效日期");
        header.createCell(11).setCellValue("失效日期");
        header.createCell(12).setCellValue("附件数");
        int rowIndex = 1;
        for (Tag e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getName()));
            row.createCell(1).setCellValue(cellText(e.getType()));
            row.createCell(2).setCellValue(cellText(e.getColor()));
            row.createCell(3).setCellValue(cellNum(e.getSort()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getRemark()));
            row.createCell(6).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(7).setCellValue(cellNum(e.getPriority()));
            row.createCell(8).setCellValue(cellText(e.getSource()));
            row.createCell(9).setCellValue(cellText(e.getVersion()));
            row.createCell(10).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(11).setCellValue(cellText(e.getExpireDate()));
            row.createCell(12).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("标签管理.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询标签管理")
@GetMapping("/{id}")
public Result<TagVO> getById(@PathVariable("id") Long id) {
    Tag entity = tagService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    TagVO vo = new TagVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增标签管理")
@Log(title = "标签管理", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody TagSaveDTO dto) {
    Tag entity = new Tag();
    BeanUtils.copyProperties(dto, entity);
    tagService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改标签管理")
@Log(title = "标签管理", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody TagSaveDTO dto) {
    Tag entity = new Tag();
    BeanUtils.copyProperties(dto, entity);
    tagService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除标签管理")
@Log(title = "标签管理", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    tagService.removeById(id);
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
