package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 党费缴纳记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_fee")
public class VillagePartyFee extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 会员ID
     */
    private Long memberId;

    /**
     * 缴费月份
     */
    private LocalDate feeMonth;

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
     * 记录人
     */
    private String recorder;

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
