package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村集体资源性资产
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_resource")
public class VillageResource extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String resourceNo;

    /**
     * 名称
     */
    private String name;

    /**
     * 资源类型
     */
    private String resourceType;

    /**
     * 位置
     */
    private String location;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 业主ID
     */
    private Long ownerId;

    /**
     * 发包状态
     */
    private String contractStatus;

    /**
     * 金额
     */
    private BigDecimal amount;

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
