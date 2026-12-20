package com.village_affairs.dto;

import java.time.LocalDateTime;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 三务公开信息保存 DTO（新增/修改）
 */
@Data
public class VillageDisclosureSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String disclosureNo;
    @Size(max = 255, message = "标题长度不能超过255")
    private String title;
    @Size(max = 64, message = "类别长度不能超过64")
    private String category;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    private String content;
    private Long publisherId;
    private LocalDateTime publishTime;
    @Size(max = 64, message = "公开范围长度不能超过64")
    private String scope;
    private Integer priority;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
