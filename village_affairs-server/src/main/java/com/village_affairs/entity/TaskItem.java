package com.village_affairs.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 任务明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("task_item")
public class TaskItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务ID
     */
    private Long taskId;

    /**
     * 事项名称
     */
    private String itemName;

    /**
     * 内容
     */
    private String content;

    /**
     * 处理人ID
     */
    private Long assigneeId;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 时间
     */
    private LocalDateTime dueTime;

    /**
     * 时间
     */
    private LocalDateTime finishTime;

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
