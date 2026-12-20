package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 土地流转备案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_land_transfer")
public class VillageLandTransfer extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String transferNo;

    /**
     * parcelID
     */
    private Long parcelId;

    /**
     * 转出方
     */
    private String transferFrom;

    /**
     * 转入方
     */
    private String transferTo;

    /**
     * 流转方式
     */
    private String transferType;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 开始时间
     */
    private LocalDateTime start;

    /**
     * 结束时间
     */
    private LocalDateTime end;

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
