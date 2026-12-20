package com.village_affairs.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 便民服务事项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_service_item")
public class VillageServiceItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 事项编码
     */
    private String itemCode;

    /**
     * 事项名称
     */
    private String itemName;

    /**
     * 类别
     */
    private String category;

    /**
     * 类型
     */
    private String type;

    /**
     * 预算部门
     */
    private String department;

    /**
     * 承诺时限
     */
    private Integer limitDays;

    /**
     * 收费标准
     */
    private BigDecimal fee;

    /**
     * 申报材料
     */
    private String material;

    /**
     * 办理渠道
     */
    private String channel;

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
     * 版本
     */
    private String version;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
