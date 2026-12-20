package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 治理网格
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_grid")
public class VillageGrid extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 编码
     */
    private String gridCode;

    /**
     * 名称
     */
    private String gridName;

    /**
     * villageID
     */
    private Long villageId;

    /**
     * 网格长
     */
    private String gridHead;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 人口数
     */
    private Integer population;

    /**
     * 户数
     */
    private Integer households;

    /**
     * 管辖边界
     */
    private String boundary;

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
