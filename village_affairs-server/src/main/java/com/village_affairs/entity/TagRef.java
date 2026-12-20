package com.village_affairs.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 标签关联
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tag_ref")
public class TagRef extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 业务类型
     */
    private String bizType;

    /**
     * 业务ID
     */
    private Long bizId;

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
