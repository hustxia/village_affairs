package com.village_affairs.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审计追踪
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("audit_trail")
public class AuditTrail extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 业务类型
     */
    private String bizType;

    /**
     * 业务ID
     */
    private Long bizId;

    /**
     * 动作
     */
    private String action;

    /**
     * 操作人ID
     */
    private Long actorId;

    /**
     * 名称
     */
    private String actorName;

    /**
     * 详情
     */
    private String detail;

    /**
     * IP地址
     */
    private String ip;

    /**
     * 时间
     */
    private LocalDateTime actionTime;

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
