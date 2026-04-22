package com.zeeyeh.aletheia.config.model.vo;


import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 配置组响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigGroup.class)
public class ConfigGroupVo {

    /**
     * 配置组Id
     */
    private Long id;

    /**
     * 分组唯一标识
     */
    private String key;

    /**
     * 分组名称
     */
    private String name;

    /**
     * 分组描述
     */
    private String description;

    /**
     * 排序编号
     */
    private Integer sort;

    /**
     * 状态：0禁用，1启用
     */
    private FlagEnums status;

    /**
     * 是否内置：0否，1是
     */
    private FlagEnums builtIn;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private Long createdBy;

    /**
     * 更新人
     */
    private Long updatedBy;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
