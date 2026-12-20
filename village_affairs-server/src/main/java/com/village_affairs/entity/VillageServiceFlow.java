package com.village_affairs.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 办事办理环节
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_service_flow")
public class VillageServiceFlow extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * applyID
     */
    private Long applyId;

    /**
     * 环节名称
     */
    private String nodeName;

    /**
     * 节点顺序
     */
    private String nodeOrder;

    /**
     * 处理人ID
     */
    private Long handlerId;

    /**
     * 动作
     */
    private String action;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 意见
     */
    private String comment;

    /**
     * 时间
     */
    private LocalDateTime handleTime;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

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
