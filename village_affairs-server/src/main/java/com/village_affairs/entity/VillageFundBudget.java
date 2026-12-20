package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村级年度财务预算
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_fund_budget")
public class VillageFundBudget extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String budgetNo;

    /**
     * 年份
     */
    private Integer year;

    /**
     * 预算部门
     */
    private String department;

    /**
     * 类别
     */
    private String category;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 已用金额
     */
    private BigDecimal usedAmount;

    /**
     * 余额
     */
    private BigDecimal balance;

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
