package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批节点
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval_node")
public class ApprovalNode extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 审批ID
     */
    private Long approvalId;

    /**
     * 环节名称
     */
    private String nodeName;

    /**
     * 节点顺序
     */
    private String nodeOrder;

    /**
     * 处理人ID
     */
    private Long assigneeId;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 意见
     */
    private String comment;

    /**
     * 时间
     */
    private LocalDateTime handleTime;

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
