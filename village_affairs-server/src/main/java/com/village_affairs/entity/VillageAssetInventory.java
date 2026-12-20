package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 资产盘点记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_asset_inventory")
public class VillageAssetInventory extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 盘点单号
     */
    private String inventoryNo;

    /**
     * 资产ID
     */
    private Long assetId;

    /**
     * 日期
     */
    private LocalDate inventoryDate;

    /**
     * 检查人ID
     */
    private Long checkerId;

    /**
     * 实盘数量
     */
    private Integer actualQty;

    /**
     * 账面数量
     */
    private Integer bookQty;

    /**
     * 盘盈盘亏
     */
    private BigDecimal profitLoss;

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
