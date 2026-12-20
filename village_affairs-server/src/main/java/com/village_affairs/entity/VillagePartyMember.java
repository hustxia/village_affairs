package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 党员档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_member")
public class VillagePartyMember extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String memberNo;

    /**
     * 名称
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 日期
     */
    private LocalDate birthDate;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 文化程度
     */
    private String education;

    /**
     * 日期
     */
    private LocalDate joinDate;

    /**
     * 党籍状态
     */
    private String partyStatus;

    /**
     * 组织ID
     */
    private Long orgId;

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
