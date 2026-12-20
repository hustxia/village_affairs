package com.village_affairs.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 民情日志记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_mood_log")
public class VillageMoodLog extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 民情编号
     */
    private String logNo;

    /**
     * residentID
     */
    private Long residentId;

    /**
     * 类型
     */
    private String type;

    /**
     * 内容
     */
    private String content;

    /**
     * 位置
     */
    private String location;

    /**
     * 级别
     */
    private Integer level;

    /**
     * reporterID
     */
    private Long reporterId;

    /**
     * 办理状态
     */
    private String handleStatus;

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
     * 责任人ID
     */
    private Long ownerId;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
