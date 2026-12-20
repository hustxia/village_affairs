package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 矛盾纠纷案件
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_dispute")
public class VillageDispute extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String caseNo;

    /**
     * 标题
     */
    private String title;

    /**
     * 纠纷类型
     */
    private String disputeType;

    /**
     * 甲方
     */
    private String partyA;

    /**
     * 乙方
     */
    private String partyB;

    /**
     * 描述
     */
    @TableField("`desc`")
    private String desc;

    /**
     * 来源
     */
    private String source;

    /**
     * 级别
     */
    private Integer level;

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
