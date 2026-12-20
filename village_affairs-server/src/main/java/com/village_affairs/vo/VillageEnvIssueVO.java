package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 环境问题工单 VO
 */
@Data
public class VillageEnvIssueVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String issueNo;
    private String type;
    private String location;
    private String description;
    private Integer level;
    private Long reporterId;
    private Long handlerId;
    private LocalDateTime deadline;
    private String result;
    private Integer status;
    private String remark;
    private Integer priority;
    private String source;
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
