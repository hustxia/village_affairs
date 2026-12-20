package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村民人口档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_resident")
public class VillageResident extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 名称
     */
    private String residentName;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 性别
     */
    private String gender;

    /**
     * 日期
     */
    private LocalDate birthDate;

    /**
     * 民族
     */
    private String ethnicity;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 文化程度
     */
    private String education;

    /**
     * 职业
     */
    private String occupation;

    /**
     * householdID
     */
    private Long householdId;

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
