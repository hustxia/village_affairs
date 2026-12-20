package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 重点工作督办
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_task")
public class VillageTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String taskNo;

    /**
     * 标题
     */
    private String title;

    /**
     * 类型
     */
    private String type;

    /**
     * 来源
     */
    private String source;

    /**
     * 内容
     */
    private String content;

    /**
     * 处理人ID
     */
    private Long assigneeId;

    /**
     * 开始时间
     */
    private LocalDateTime start;

    /**
     * 时间
     */
    private LocalDateTime dueTime;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 进度
     */
    private Integer progress;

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
