package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 三会一课记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_party_meeting")
public class VillagePartyMeeting extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String meetingNo;

    /**
     * 会议类型
     */
    private String meetingType;

    /**
     * 标题
     */
    private String title;

    /**
     * 主题
     */
    private String subject;

    /**
     * 日期
     */
    private LocalDate meetingDate;

    /**
     * 主持人
     */
    private String host;

    /**
     * 记录人
     */
    private String recorder;

    /**
     * 数量
     */
    private Integer attendCount;

    /**
     * 位置
     */
    private String location;

    /**
     * 内容
     */
    private String content;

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
