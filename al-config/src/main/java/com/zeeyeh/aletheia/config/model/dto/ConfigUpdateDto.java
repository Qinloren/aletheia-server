package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.config.model.entity.Config;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.enums.ValueTypes;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置创建请求
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Config.class)
public class ConfigUpdateDto {

    /**
     * 配置Id
     */
    private Long id;

    /**
     * 分组Id
     */
    private Long groupId;

    /**
     * 配置唯一标识
     */
    private String key;

    /**
     * 配置名称
     */
    private String name;

    /**
     * 配置值
     */
    private String value;

    /**
     * 值类型
     */
    private ValueTypes valueType;

    /**
     * 默认值
     */
    private String defaultValue;

    /**
     * 可选项JSON，适用于下拉枚举
     */
    private String optionsJson;

    /**
     * 是否必填
     */
    private FlagEnums required;

    /**
     * 是否可编辑
     */
    private FlagEnums editable;

    /**
     * 是否前台可见
     */
    private FlagEnums visible;

    /**
     * 是否加密存储
     */
    private FlagEnums encrypted;

    /**
     * 是否内置：0-否，1是
     */
    private FlagEnums builtIn;
    /**
     * 状态
     */
    private FlagEnums status;

    /**
     * 排序编号
     */
    private Integer sort;

    /**
     * 备注
     */
    private String remark;
}
