package com.village_affairs.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 办件评价反馈
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_service_evaluate")
public class VillageServiceEvaluate extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * applyID
     */
    private Long applyId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 评分
     */
    private BigDecimal score;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 内容
     */
    private String content;

    /**
     * 评价日期
     */
    private String evaluateDate;

    /**
     * 回复
     */
    private String reply;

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
