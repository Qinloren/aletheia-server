package com.zeeyeh.aletheia.config.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 配置分组表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_config_group")
public class ConfigGroup implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 配置组Id
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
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

    /**
     * 是否删除
     */
    @Column(isLogicDelete = true)
    private Integer deleted;
}
