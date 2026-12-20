package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 人口变动记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_population_change")
public class VillagePopulationChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * residentID
     */
    private Long residentId;

    /**
     * 变动类型
     */
    private String changeType;

    /**
     * 日期
     */
    private LocalDate changeDate;

    /**
     * 原住址
     */
    private String fromAddr;

    /**
     * 现住址
     */
    private String toAddr;

    /**
     * 原因
     */
    private String reason;

    /**
     * 经办人
     */
    private String handler;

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
