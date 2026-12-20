package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 审批单 VO
 */
@Data
public class ApprovalVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String no;
    private String title;
    private String type;
    private Long applicantId;
    private Long deptId;
    private BigDecimal amount;
    private Integer status;
    private String currentNode;
    private String result;
    private String reason;
    private LocalDateTime submitTime;
    private LocalDateTime finishTime;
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
