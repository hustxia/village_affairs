package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 任务明细 VO
 */
@Data
public class TaskItemVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long taskId;
    private String itemName;
    private String content;
    private Long assigneeId;
    private Integer status;
    private LocalDateTime dueTime;
    private LocalDateTime finishTime;
    private String remark;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
