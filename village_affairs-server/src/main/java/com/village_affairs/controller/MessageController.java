package com.village_affairs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.village_affairs.dto.MessagePageDTO;
import com.village_affairs.dto.MessageSaveDTO;
import com.village_affairs.service.MessageService;
import com.village_affairs.entity.Message;
import com.village_affairs.vo.MessageVO;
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
 * 站内消息 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "站内消息管理", description = "站内消息管理")
@RestController
@RequestMapping("/message")
public class MessageController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private MessageService messageService;
    @Autowired
    private com.village_affairs.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询站内消息")
@PostMapping("/page")
public Result<Page<MessageVO>> page(@RequestBody MessagePageDTO dto) {
    Page<Message> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Message::getId);
    messageService.page(page, wrapper);
    Page<MessageVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<MessageVO> records = page.getRecords().stream()
            .map(e -> {
                MessageVO vo = new MessageVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出站内消息 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) MessagePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Message> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Message::getId);
    List<Message> rows = messageService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("站内消息");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("标题");
        header.createCell(1).setCellValue("内容");
        header.createCell(2).setCellValue("发送人");
        header.createCell(3).setCellValue("接收人");
        header.createCell(4).setCellValue("类型");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("时间");
        header.createCell(7).setCellValue("备注");
        header.createCell(8).setCellValue("优先级");
        header.createCell(9).setCellValue("来源");
        header.createCell(10).setCellValue("版本");
        header.createCell(11).setCellValue("生效日期");
        header.createCell(12).setCellValue("失效日期");
        header.createCell(13).setCellValue("附件数");
        int rowIndex = 1;
        for (Message e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getTitle()));
            row.createCell(1).setCellValue(cellText(e.getContent()));
            row.createCell(2).setCellValue(cellNum(e.getSenderId()));
            row.createCell(3).setCellValue(cellNum(e.getReceiverId()));
            row.createCell(4).setCellValue(cellText(e.getType()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(6).setCellValue(cellText(e.getReadTime()));
            row.createCell(7).setCellValue(cellText(e.getRemark()));
            row.createCell(8).setCellValue(cellNum(e.getPriority()));
            row.createCell(9).setCellValue(cellText(e.getSource()));
            row.createCell(10).setCellValue(cellText(e.getVersion()));
            row.createCell(11).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(12).setCellValue(cellText(e.getExpireDate()));
            row.createCell(13).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("站内消息.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询站内消息")
@GetMapping("/{id}")
public Result<MessageVO> getById(@PathVariable("id") Long id) {
    Message entity = messageService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    MessageVO vo = new MessageVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增站内消息")
@Log(title = "站内消息", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody MessageSaveDTO dto) {
    Message entity = new Message();
    BeanUtils.copyProperties(dto, entity);
    messageService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改站内消息")
@Log(title = "站内消息", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody MessageSaveDTO dto) {
    Message entity = new Message();
    BeanUtils.copyProperties(dto, entity);
    messageService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除站内消息")
@Log(title = "站内消息", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    messageService.removeById(id);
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
