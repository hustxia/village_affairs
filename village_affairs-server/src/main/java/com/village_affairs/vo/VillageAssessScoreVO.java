package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 考核打分明细 VO
 */
@Data
public class VillageAssessScoreVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long planId;
    private Long targetId;
    private String targetName;
    private BigDecimal score;
    private Integer level;
    private Long reviewerId;
    private LocalDate assessDate;
    private String comment;
    private Integer status;
    private String remark;
    private String source;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
