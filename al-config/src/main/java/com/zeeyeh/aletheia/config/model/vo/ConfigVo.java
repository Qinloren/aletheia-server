package com.zeeyeh.aletheia.config.model.vo;


import com.zeeyeh.aletheia.common.db.enums.FlagEnums;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import com.zeeyeh.aletheia.config.model.entity.Config;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 配置响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Config.class)
public class ConfigVo {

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
     * 值类型：0字符串，1数字，2布尔，3JSON，4富文本
     */
    private ValueTypes valueType;

    /**
     * 默认值
     */
    private String defaultValue;

    /**
     * 是否必填：0否，1是
     */
    private FlagEnums requiredFlag;

    /**
     * 是否可编辑：0否，1是
     */
    private FlagEnums editableFlag;

    /**
     * 是否前台可见：0否，1是，json条件字符串
     */
    private String visibleFlag;

    /**
     * 是否加密存储：0否，1是
     */
    private FlagEnums encryptedFlag;

    /**
     * 排序编号
     */
    private Integer sort;

    /**
     * 状态： 0禁用， 1启用
     */
    private FlagEnums status;

    /**
     * 是否内置： 0否，1是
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
