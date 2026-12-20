package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 大屏数据快照
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_dashboard_snapshot")
public class VillageDashboardSnapshot extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 日期
     */
    private LocalDate snapshotDate;

    /**
     * metricID
     */
    private Long metricId;

    /**
     * 值
     */
    private String value;

    /**
     * 统计维度
     */
    private String dimension;

    /**
     * 扩展数据
     */
    private String dataJson;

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
