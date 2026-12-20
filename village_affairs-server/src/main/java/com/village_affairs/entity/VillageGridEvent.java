package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 网格事件上报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_grid_event")
public class VillageGridEvent extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String eventNo;

    /**
     * gridID
     */
    private Long gridId;

    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 标题
     */
    private String title;

    /**
     * 描述
     */
    @TableField("`desc`")
    private String desc;

    /**
     * 位置
     */
    private String location;

    /**
     * 上报人
     */
    private String reporter;

    /**
     * 时间
     */
    private LocalDateTime reportTime;

    /**
     * 处理人ID
     */
    private Long handlerId;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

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
