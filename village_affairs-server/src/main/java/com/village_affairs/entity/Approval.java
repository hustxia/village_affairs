package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("approval")
public class Approval extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String no;

    /**
     * 标题
     */
    private String title;

    /**
     * 类型
     */
    private String type;

    /**
     * 申请人ID
     */
    private Long applicantId;

    /**
     * 部门ID
     */
    private Long deptId;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 当前节点
     */
    private String currentNode;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 原因
     */
    private String reason;

    /**
     * 时间
     */
    private LocalDateTime submitTime;

    /**
     * 时间
     */
    private LocalDateTime finishTime;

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
