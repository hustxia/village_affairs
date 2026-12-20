package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 督办考核评分
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_task_score")
public class VillageTaskScore extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务ID
     */
    private Long taskId;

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
    private LocalDate scoreDate;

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
