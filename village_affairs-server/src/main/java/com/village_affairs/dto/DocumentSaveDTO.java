package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文档管理保存 DTO（新增/修改）
 */
@Data
public class DocumentSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "单号长度不能超过64")
    private String no;
    @Size(max = 255, message = "标题长度不能超过255")
    private String title;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    @Size(max = 512, message = "文件路径长度不能超过512")
    private String filePath;
    private Long ownerId;
    private Long deptId;
    private Integer status;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Integer priority;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    private Integer attachmentCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
