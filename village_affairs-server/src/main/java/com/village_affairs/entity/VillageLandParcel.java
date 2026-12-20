package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 土地确权地块
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_land_parcel")
public class VillageLandParcel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String parcelNo;

    /**
     * 名称
     */
    private String name;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 土地类型
     */
    private String landType;

    /**
     * 位置
     */
    private String location;

    /**
     * 东至
     */
    private String eastTo;

    /**
     * 西至
     */
    private String westTo;

    /**
     * 南至
     */
    private String southTo;

    /**
     * 北至
     */
    private String northTo;

    /**
     * 业主ID
     */
    private Long ownerId;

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
