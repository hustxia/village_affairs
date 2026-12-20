package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 办事申报材料
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_service_material")
public class VillageServiceMaterial extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * applyID
     */
    private Long applyId;

    /**
     * 名称
     */
    private String materialName;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 是否必需
     */
    private Integer isRequired;

    /**
     * 日期
     */
    private LocalDate submitDate;

    /**
     * 评审人ID
     */
    private Long reviewerId;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 失效日期
     */
    private LocalDate expireDate;

    /**
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
