package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考核结果汇总
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_assess_result")
public class VillageAssessResult extends BaseEntity {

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
     * 总分
     */
    private String totalScore;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 排名
     */
    @TableField("`rank`")
    private Integer rank;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 发布日期
     */
    private String publishDate;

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
