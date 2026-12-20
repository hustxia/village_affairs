package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 环卫设施台账
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_env_facility")
public class VillageEnvFacility extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String facilityNo;

    /**
     * 名称
     */
    private String name;

    /**
     * 类型
     */
    private String type;

    /**
     * 位置
     */
    private String location;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 日期
     */
    private LocalDate installDate;

    /**
     * 保管人ID
     */
    private Long custodianId;

    /**
     * 设施状况
     */
    @TableField("`condition`")
    private String condition;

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
