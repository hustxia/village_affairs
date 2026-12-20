package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 村组区划保存 DTO（新增/修改）
 */
@Data
public class VillageAreaSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "编码长度不能超过64")
    private String areaCode;
    @Size(max = 128, message = "名称长度不能超过128")
    private String areaName;
    private Long parentId;
    @Size(max = 64, message = "行政层级长度不能超过64")
    private String areaLevel;
    @Size(max = 64, message = "区域类型长度不能超过64")
    private String areaType;
    private Integer population;
    private Integer households;
    @Size(max = 64, message = "负责人长度不能超过64")
    private String leader;
    @Size(max = 20, message = "负责人电话长度不能超过20")
    private String leaderPhone;
    private Integer sort;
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
