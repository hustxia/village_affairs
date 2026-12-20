package com.village_affairs.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 资金收支流水保存 DTO（新增/修改）
 */
@Data
public class VillageFundTransactionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String transactionNo;
    private Long accountId;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    @Size(max = 64, message = "收支方向长度不能超过64")
    private String direction;
    private BigDecimal amount;
    @Size(max = 64, message = "变更前余额长度不能超过64")
    private String beforeBalance;
    @Size(max = 64, message = "变更后余额长度不能超过64")
    private String afterBalance;
    @Size(max = 64, message = "摘要长度不能超过64")
    private String summary;
    private LocalDate transactionDate;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
