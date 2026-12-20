package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 民主表决事项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_vote")
public class VillageVote extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String voteNo;

    /**
     * motionID
     */
    private Long motionId;

    /**
     * 标题
     */
    private String title;

    /**
     * 表决方式
     */
    private String voteType;

    /**
     * 赞成票数
     */
    private Integer yesCount;

    /**
     * 反对票数
     */
    private Integer noCount;

    /**
     * 弃权票数
     */
    private Integer abstainCount;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 时间
     */
    private LocalDateTime voteTime;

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
