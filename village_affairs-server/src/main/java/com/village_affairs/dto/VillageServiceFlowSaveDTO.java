package com.village_affairs.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 办事办理环节保存 DTO（新增/修改）
 */
@Data
public class VillageServiceFlowSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long applyId;
    @Size(max = 64, message = "环节名称长度不能超过64")
    private String nodeName;
    @Size(max = 64, message = "节点顺序长度不能超过64")
    private String nodeOrder;
    private Long handlerId;
    @Size(max = 64, message = "动作长度不能超过64")
    private String action;
    @Size(max = 512, message = "处理结果长度不能超过512")
    private String result;
    @Size(max = 512, message = "意见长度不能超过512")
    private String comment;
    private LocalDateTime handleTime;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
