package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 三务公开信息 VO
 */
@Data
public class VillageDisclosureVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String disclosureNo;
    private String title;
    private String category;
    private String type;
    private String content;
    private Long publisherId;
    private LocalDateTime publishTime;
    private String scope;
    private Integer priority;
    private Integer status;
    private String remark;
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
