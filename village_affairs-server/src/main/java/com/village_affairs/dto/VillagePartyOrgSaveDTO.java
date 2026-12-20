package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 村党组织保存 DTO（新增/修改）
 */
@Data
public class VillagePartyOrgSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 128, message = "名称长度不能超过128")
    private String orgName;
    @Size(max = 64, message = "组织类型长度不能超过64")
    private String orgType;
    private Long parentId;
    private Long villageId;
    @Size(max = 64, message = "党组织书记长度不能超过64")
    private String secretary;
    private Integer memberCount;
    @Size(max = 20, message = "手机号长度不能超过20")
    private String phone;
    @Size(max = 255, message = "地址长度不能超过255")
    private String addr;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    private Integer priority;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
