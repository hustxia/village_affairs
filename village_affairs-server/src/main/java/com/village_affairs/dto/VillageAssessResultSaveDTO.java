package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 考核结果汇总保存 DTO（新增/修改）
 */
@Data
public class VillageAssessResultSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long planId;
    private Long targetId;
    @Size(max = 64, message = "考核对象名称长度不能超过64")
    private String targetName;
    @Size(max = 64, message = "总分长度不能超过64")
    private String totalScore;
    private Integer level;
    private Integer rank;
    @Size(max = 512, message = "处理结果长度不能超过512")
    private String result;
    @Size(max = 64, message = "发布日期长度不能超过64")
    private String publishDate;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    private Integer priority;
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
