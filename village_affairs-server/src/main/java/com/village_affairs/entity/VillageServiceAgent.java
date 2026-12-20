package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 帮办代办员管理
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_service_agent")
public class VillageServiceAgent extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 代办员姓名
     */
    private String agentName;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 手机号
     */
    private String phone;

    /**
     * villageID
     */
    private Long villageId;

    /**
     * 公开范围
     */
    private String scope;

    /**
     * 数量
     */
    private Integer serviceCount;

    /**
     * 级别
     */
    private Integer level;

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
