package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 民情走访记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_mood_visit")
public class VillageMoodVisit extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * residentID
     */
    private Long residentId;

    /**
     * 访客ID
     */
    private Long visitorId;

    /**
     * 日期
     */
    private LocalDate visitDate;

    /**
     * 类型
     */
    private String type;

    /**
     * 内容
     */
    private String content;

    /**
     * 反映问题
     */
    private String problem;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 满意度
     */
    private String satisfaction;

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
