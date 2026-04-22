package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置组创建请求实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigGroup.class)
public class ConfigGroupUpdateDto {

    /**
     * 分组Id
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
     * 是否内置：0否，1是
     */
    private FlagEnums builtIn;

    /**
     * 状态：0-禁用，1-启用
     */
    private FlagEnums status;

    /**
     * 备注
     */
    private String remark;
}
