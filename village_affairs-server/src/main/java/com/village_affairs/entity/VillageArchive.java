package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 村务档案目录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_archive")
public class VillageArchive extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String archiveNo;

    /**
     * 标题
     */
    private String title;

    /**
     * 类别
     */
    private String category;

    /**
     * 档案类型
     */
    private String archiveType;

    /**
     * 产权人
     */
    private String ownerName;

    /**
     * 日期
     */
    private LocalDate fileDate;

    /**
     * 保管期限
     */
    private String retention;

    /**
     * 密级
     */
    private String secretLevel;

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
