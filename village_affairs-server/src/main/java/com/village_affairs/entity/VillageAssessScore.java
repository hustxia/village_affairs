package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考核打分明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_assess_score")
public class VillageAssessScore extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 计划ID
     */
    private Long planId;

    /**
     * targetID
     */
    private Long targetId;

    /**
     * 考核对象名称
     */
    private String targetName;

    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 评审人ID
     */
    private Long reviewerId;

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
