package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 资金收支流水 VO
 */
@Data
public class VillageFundTransactionVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String transactionNo;
    private Long accountId;
    private String type;
    private String direction;
    private BigDecimal amount;
    private String beforeBalance;
    private String afterBalance;
    private String summary;
    private LocalDate transactionDate;
    private Integer status;
    private String remark;
    private Long ownerId;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
