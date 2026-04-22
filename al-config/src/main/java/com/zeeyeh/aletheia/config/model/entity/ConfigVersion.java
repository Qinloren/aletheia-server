package com.zeeyeh.aletheia.config.model.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 配置版本表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_config_version")
public class ConfigVersion implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 配置Id
     */
    @Id(keyType = KeyType.None)
    private Long configId;

    /**
     * 最新版本
     */
    private Integer version;
}
