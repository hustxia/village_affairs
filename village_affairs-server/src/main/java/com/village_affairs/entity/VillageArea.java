package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村组区划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_area")
public class VillageArea extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 编码
     */
    private String areaCode;

    /**
     * 名称
     */
    private String areaName;

    /**
     * 上级ID
     */
    private Long parentId;

    /**
     * 行政层级
     */
    private String areaLevel;

    /**
     * 区域类型
     */
    private String areaType;

    /**
     * 人口数
     */
    private Integer population;

    /**
     * 户数
     */
    private Integer households;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 负责人电话
     */
    private String leaderPhone;

    /**
     * 排序
     */
    private Integer sort;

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
