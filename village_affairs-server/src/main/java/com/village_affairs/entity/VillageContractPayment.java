package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同款项收付
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_contract_payment")
public class VillageContractPayment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 合同ID
     */
    private Long contractId;

    /**
     * 单号
     */
    private String paymentNo;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 日期
     */
    private LocalDate payDate;

    /**
     * 缴费方式
     */
    private String payMethod;

    /**
     * 付款方
     */
    private String payer;

    /**
     * 收款方
     */
    private String receiver;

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
     * 优先级
     */
    private Integer priority;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 失效日期
     */
    private LocalDate expireDate;

    /**
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
