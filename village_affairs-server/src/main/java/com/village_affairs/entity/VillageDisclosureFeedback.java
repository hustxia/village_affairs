package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 公开意见反馈
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_disclosure_feedback")
public class VillageDisclosureFeedback extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * disclosureID
     */
    private Long disclosureId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 内容
     */
    private String content;

    /**
     * 类型
     */
    private String type;

    /**
     * 回复
     */
    private String reply;

    /**
     * 回复人
     */
    private String replyBy;

    /**
     * 时间
     */
    private LocalDateTime replyTime;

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
