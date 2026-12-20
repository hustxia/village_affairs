package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 党员志愿服务
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_volunteer")
public class VillagePartyVolunteer extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * activityID
     */
    private Long activityId;

    /**
     * 会员ID
     */
    private Long memberId;

    /**
     * 服务类型
     */
    private String serviceType;

    /**
     * 服务时长
     */
    private Integer serviceTime;

    /**
     * 小时数
     */
    private Integer hours;

    /**
     * 服务内容
     */
    private String serviceContent;

    /**
     * 位置
     */
    private String location;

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
