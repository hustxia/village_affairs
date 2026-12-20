package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文档管理
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("document")
public class Document extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String no;

    /**
     * 标题
     */
    private String title;

    /**
     * 类型
     */
    private String type;

    /**
     * 版本
     */
    private String version;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 业主ID
     */
    private Long ownerId;

    /**
     * 部门ID
     */
    private Long deptId;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 日期
     */
    private LocalDate effectiveDate;

    /**
     * 日期
     */
    private LocalDate expireDate;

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
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
