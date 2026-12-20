package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 土地承包合同
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_land_contract")
public class VillageLandContract extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String contractNo;

    /**
     * parcelID
     */
    private Long parcelId;

    /**
     * 承包方
     */
    private String contractor;

    /**
     * contractorID
     */
    private Long contractorId;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 开始时间
     */
    private LocalDateTime start;

    /**
     * 结束时间
     */
    private LocalDateTime end;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 承包用途
     */
    private String purpose;

    /**
     * 日期
     */
    private LocalDate signDate;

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
