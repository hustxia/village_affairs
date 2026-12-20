package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 农村房屋台账
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_house")
public class VillageHouse extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String houseNo;

    /**
     * householdID
     */
    private Long householdId;

    /**
     * 地址
     */
    private String addr;

    /**
     * 房屋结构
     */
    private String structure;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 楼层数
     */
    private Integer floors;

    /**
     * 建成年份
     */
    private Integer buildYear;

    /**
     * 房屋用途
     */
    @TableField("`usage`")
    private String usage;

    /**
     * 产权人
     */
    private String ownerName;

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
