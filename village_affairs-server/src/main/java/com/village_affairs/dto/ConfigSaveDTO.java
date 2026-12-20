package com.village_affairs.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 系统配置保存 DTO（新增/修改）
 */
@Data
public class ConfigSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "配置键长度不能超过64")
    private String configKey;
    @Size(max = 128, message = "名称长度不能超过128")
    private String name;
    @Size(max = 512, message = "值长度不能超过512")
    private String value;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    @Size(max = 128, message = "名称长度不能超过128")
    private String groupName;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
