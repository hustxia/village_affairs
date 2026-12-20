package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 督办任务分派
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_task_assign")
public class VillageTaskAssign extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务ID
     */
    private Long taskId;

    /**
     * 处理人ID
     */
    private Long assigneeId;

    /**
     * assignerID
     */
    private Long assignerId;

    /**
     * 日期
     */
    private LocalDate assignDate;

    /**
     * 任务要求
     */
    private String requirement;

    /**
     * 截止时间
     */
    private LocalDateTime deadline;

    /**
     * 处理结果
     */
    private String result;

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
