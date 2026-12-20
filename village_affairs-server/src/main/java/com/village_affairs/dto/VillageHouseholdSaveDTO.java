package com.village_affairs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 户籍户档案保存 DTO（新增/修改）
 */
@Data
public class VillageHouseholdSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String householdNo;
    @Size(max = 64, message = "户主姓名长度不能超过64")
    private String headName;
    @Size(max = 64, message = "户主身份证号长度不能超过64")
    private String headIdCard;
    private Integer memberCount;
    @Size(max = 255, message = "地址长度不能超过255")
    private String addr;
    private BigDecimal area;
    @Size(max = 64, message = "户籍类型长度不能超过64")
    private String householdType;
    private Long villageId;
    private Long gridId;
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
