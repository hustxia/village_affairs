package com.village_affairs.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.village_affairs.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 人居环境检查
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("village_env_inspect")
public class VillageEnvInspect extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 单号
     */
    private String inspectNo;

    /**
     * 类型
     */
    private String type;

    /**
     * 位置
     */
    private String location;

    /**
     * 检查人ID
     */
    private Long checkerId;

    /**
     * 日期
     */
    private LocalDate inspectDate;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 级别
     */
    private Integer level;

    /**
     * 反映问题
     */
    private String problem;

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
