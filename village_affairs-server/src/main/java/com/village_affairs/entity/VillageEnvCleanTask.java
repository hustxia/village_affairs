package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 保洁清运任务
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_env_clean_task")
public class VillageEnvCleanTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String taskNo;

    /**
     * 面积
     */
    private BigDecimal area;

    /**
     * 保洁员
     */
    private String cleaner;

    /**
     * 日期
     */
    private LocalDate cleanDate;

    /**
     * 清扫类型
     */
    private String cleanType;

    /**
     * 清扫面积
     */
    private BigDecimal areaSize;

    /**
     * 小时数
     */
    private Integer hours;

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
