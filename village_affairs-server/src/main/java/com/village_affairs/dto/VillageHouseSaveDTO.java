package com.village_affairs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 农村房屋台账保存 DTO（新增/修改）
 */
@Data
public class VillageHouseSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String houseNo;
    private Long householdId;
    @Size(max = 255, message = "地址长度不能超过255")
    private String addr;
    @Size(max = 64, message = "房屋结构长度不能超过64")
    private String structure;
    private BigDecimal area;
    private Integer floors;
    private Integer buildYear;
    @Size(max = 255, message = "房屋用途长度不能超过255")
    private String usage;
    @Size(max = 64, message = "产权人长度不能超过64")
    private String ownerName;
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
