package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村党组织
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_org")
public class VillagePartyOrg extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 名称
     */
    private String orgName;

    /**
     * 组织类型
     */
    private String orgType;

    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * villageID
     */
    private Long villageId;

    /**
     * 党组织书记
     */
    private String secretary;

    /**
     * 数量
     */
    private Integer memberCount;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 地址
     */
    private String addr;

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
