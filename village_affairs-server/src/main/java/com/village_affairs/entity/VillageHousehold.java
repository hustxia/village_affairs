package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 户籍户档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_household")
public class VillageHousehold extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String householdNo;

    /**
     * 户主姓名
     */
    private String headName;

    /**
     * 户主身份证号
     */
    private String headIdCard;

    /**
     * 数量
     */
    private Integer memberCount;

    /**
     * 地址
     */
    private String addr;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 户籍类型
     */
    private String householdType;

    /**
     * villageID
     */
    private Long villageId;

    /**
     * gridID
     */
    private Long gridId;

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
