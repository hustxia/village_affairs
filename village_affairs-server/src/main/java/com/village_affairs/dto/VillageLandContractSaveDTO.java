package com.village_affairs.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 土地承包合同保存 DTO（新增/修改）
 */
@Data
public class VillageLandContractSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String contractNo;
    private Long parcelId;
    @Size(max = 64, message = "承包方长度不能超过64")
    private String contractor;
    private Long contractorId;
    private BigDecimal area;
    private LocalDateTime start;
    private LocalDateTime end;
    private BigDecimal amount;
    @Size(max = 64, message = "承包用途长度不能超过64")
    private String purpose;
    private LocalDate signDate;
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
