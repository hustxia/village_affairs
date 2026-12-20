package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 办事办理环节 VO
 */
@Data
public class VillageServiceFlowVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long applyId;
    private String nodeName;
    private String nodeOrder;
    private Long handlerId;
    private String action;
    private String result;
    private String comment;
    private LocalDateTime handleTime;
    private Integer status;
    private String remark;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
