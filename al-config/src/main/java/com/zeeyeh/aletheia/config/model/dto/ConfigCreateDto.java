package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.common.db.enums.FlagEnums;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import com.zeeyeh.aletheia.config.model.entity.Config;
import io.github.linpeilie.annotations.AutoMapper;
import io.github.linpeilie.annotations.AutoMapping;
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
public class ConfigCreateDto {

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
     * 是否必填
     */
    @AutoMapping(target = "requiredFlag")
    private FlagEnums required;

    /**
     * 是否可编辑
     */
    @AutoMapping(target = "editableFlag")
    private FlagEnums editable;

    /**
     * 是否前台可见
     */
    private String visible;

    /**
     * 是否加密存储
     */
    @AutoMapping(target = "encryptedFlag")
    private FlagEnums encrypted;

    /**
     * 是否内置：0-否，1是
     */
    private FlagEnums builtIn;

    /**
     * 排序编号
     */
    private Integer sort;

    /**
     * 备注
     */
    private String remark;
}
