package com.village_affairs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 村情大屏指标保存 DTO（新增/修改）
 */
@Data
public class VillageDashboardMetricSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "指标编码长度不能超过64")
    private String metricCode;
    @Size(max = 64, message = "指标名称长度不能超过64")
    private String metricName;
    @Size(max = 64, message = "类别长度不能超过64")
    private String category;
    @Size(max = 64, message = "类型长度不能超过64")
    private String type;
    @Size(max = 512, message = "值长度不能超过512")
    private String value;
    @Size(max = 64, message = "单位长度不能超过64")
    private String unit;
    @Size(max = 64, message = "目标值长度不能超过64")
    private String target;
    @Size(max = 64, message = "刷新周期长度不能超过64")
    private String refreshCycle;
    private Integer sort;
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
