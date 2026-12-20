package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 资金收支流水
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_fund_transaction")
public class VillageFundTransaction extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String transactionNo;

    /**
     * 账户ID
     */
    private Long accountId;

    /**
     * 类型
     */
    private String type;

    /**
     * 收支方向
     */
    private String direction;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 变更前余额
     */
    private String beforeBalance;

    /**
     * 变更后余额
     */
    private String afterBalance;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 日期
     */
    private LocalDate transactionDate;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 责任人ID
     */
    private Long ownerId;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
