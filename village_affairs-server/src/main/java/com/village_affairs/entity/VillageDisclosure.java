package com.village_affairs.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 三务公开信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_disclosure")
public class VillageDisclosure extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String disclosureNo;

    /**
     * 标题
     */
    private String title;

    /**
     * 类别
     */
    private String category;

    /**
     * 类型
     */
    private String type;

    /**
     * 内容
     */
    private String content;

    /**
     * 发布人ID
     */
    private Long publisherId;

    /**
     * 时间
     */
    private LocalDateTime publishTime;

    /**
     * 公开范围
     */
    private String scope;

    /**
     * 优先级
     */
    private Integer priority;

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
