package com.village_affairs.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 便民服务事项 VO
 */
@Data
public class VillageServiceItemVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String itemCode;
    private String itemName;
    private String category;
    private String type;
    private String department;
    private Integer limitDays;
    private BigDecimal fee;
    private String material;
    private String channel;
    private Integer status;
    private String remark;
    private Long ownerId;
    private String version;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
