package com.village_affairs.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 表决明细记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_vote_record")
public class VillageVoteRecord extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * voteID
     */
    private Long voteId;

    /**
     * voterID
     */
    private Long voterId;

    /**
     * 名称
     */
    private String voterName;

    /**
     * 表决选项
     */
    private String voteOption;

    /**
     * 时间
     */
    private LocalDateTime voteTime;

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
