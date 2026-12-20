package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 审计追踪 VO
 */
@Data
public class AuditTrailVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String bizType;
    private Long bizId;
    private String action;
    private Long actorId;
    private String actorName;
    private String detail;
    private String ip;
    private LocalDateTime actionTime;
    private String remark;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
