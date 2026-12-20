package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 资产变动登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_asset_change")
public class VillageAssetChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 资产ID
     */
    private Long assetId;

    /**
     * 变动类型
     */
    private String changeType;

    /**
     * 原因
     */
    private String reason;

    /**
     * 变更前价值
     */
    private BigDecimal beforeValue;

    /**
     * 变更后价值
     */
    private BigDecimal afterValue;

    /**
     * 日期
     */
    private LocalDate changeDate;

    /**
     * 处理人ID
     */
    private Long handlerId;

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
