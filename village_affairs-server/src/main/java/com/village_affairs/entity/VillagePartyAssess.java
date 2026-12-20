package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 党员民主评议
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_assess")
public class VillagePartyAssess extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 会员ID
     */
    private Long memberId;

    /**
     * 年份
     */
    private Integer year;

    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 评议类型
     */
    private String assessType;

    /**
     * 评议人
     */
    private String assessor;

    /**
     * 日期
     */
    private LocalDate assessDate;

    /**
     * 意见
     */
    private String comment;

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
