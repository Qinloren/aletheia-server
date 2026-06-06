package com.zeeyeh.aletheia.config.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import com.zeeyeh.aletheia.common.db.enums.FlagEnums;
import com.zeeyeh.aletheia.common.db.enums.ValueTypes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 配置项表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_config")
public class Config implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 配置Id
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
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
    private String visible;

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

    /**
     * 是否删除
     */
    @Column(isLogicDelete = true)
    private Boolean deleted;
}
