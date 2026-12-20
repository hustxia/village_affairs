package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 矛盾纠纷案件 VO
 */
@Data
public class VillageDisputeVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String caseNo;
    private String title;
    private String disputeType;
    private String partyA;
    private String partyB;
    private String desc;
    private String source;
    private Integer level;
    private Integer status;
    private String remark;
    private Long ownerId;
    private Integer priority;
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
