package com.village_affairs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 村集体资金账户保存 DTO（新增/修改）
 */
@Data
public class VillageFundAccountSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String accountNo;
    @Size(max = 64, message = "账户名称长度不能超过64")
    private String accountName;
    @Size(max = 64, message = "开户行长度不能超过64")
    private String bank;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    private BigDecimal balance;
    private Long ownerId;
    private LocalDate openDate;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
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
