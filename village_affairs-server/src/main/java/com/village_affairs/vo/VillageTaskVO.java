package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 重点工作督办 VO
 */
@Data
public class VillageTaskVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String taskNo;
    private String title;
    private String type;
    private String source;
    private String content;
    private Long assigneeId;
    private LocalDateTime start;
    private LocalDateTime dueTime;
    private Integer priority;
    private Integer progress;
    private String result;
    private Integer status;
    private String remark;
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
