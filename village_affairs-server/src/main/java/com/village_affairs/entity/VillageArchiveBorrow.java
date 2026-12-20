package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案借阅登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_archive_borrow")
public class VillageArchiveBorrow extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * archiveID
     */
    private Long archiveId;

    /**
     * 借阅人
     */
    private String borrower;

    /**
     * 日期
     */
    private LocalDate borrowDate;

    /**
     * 日期
     */
    private LocalDate returnDate;

    /**
     * 承包用途
     */
    private String purpose;

    /**
     * 审批人ID
     */
    private Long approverId;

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
