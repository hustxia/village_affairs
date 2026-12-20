package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 民情日志记录 VO
 */
@Data
public class VillageMoodLogVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String logNo;
    private Long residentId;
    private String type;
    private String content;
    private String location;
    private Integer level;
    private Long reporterId;
    private String handleStatus;
    private String result;
    private Integer status;
    private String remark;
    private Long ownerId;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
