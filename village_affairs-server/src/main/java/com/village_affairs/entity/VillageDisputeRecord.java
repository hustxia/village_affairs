package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 纠纷调解记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_dispute_record")
public class VillageDisputeRecord extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * disputeID
     */
    private Long disputeId;

    /**
     * mediatorID
     */
    private Long mediatorId;

    /**
     * 调解方式
     */
    private String method;

    /**
     * 内容
     */
    private String content;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 是否达成一致
     */
    private String agreeFlag;

    /**
     * 日期
     */
    private LocalDate recordDate;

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
