package com.village_affairs.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 操作日志保存 DTO（新增/修改）
 */
@Data
public class OperationLogSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "业务类型长度不能超过64")
    private String bizType;
    private Long bizId;
    @Size(max = 64, message = "操作长度不能超过64")
    private String operation;
    private Long operatorId;
    @Size(max = 64, message = "操作人名称长度不能超过64")
    private String operatorName;
    private String beforeData;
    private String afterData;
    @Size(max = 64, message = "IP地址长度不能超过64")
    private String ip;
    private LocalDateTime operateTime;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
