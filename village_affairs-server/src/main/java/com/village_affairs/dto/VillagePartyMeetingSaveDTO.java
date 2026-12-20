package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 三会一课记录保存 DTO（新增/修改）
 */
@Data
public class VillagePartyMeetingSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String meetingNo;
    @Size(max = 64, message = "会议类型长度不能超过64")
    private String meetingType;
    @Size(max = 255, message = "标题长度不能超过255")
    private String title;
    @Size(max = 255, message = "主题长度不能超过255")
    private String subject;
    private LocalDate meetingDate;
    @Size(max = 64, message = "主持人长度不能超过64")
    private String host;
    @Size(max = 64, message = "记录人长度不能超过64")
    private String recorder;
    private Integer attendCount;
    @Size(max = 255, message = "位置长度不能超过255")
    private String location;
    private String content;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    private Integer priority;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
