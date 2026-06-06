package com.zeeyeh.aletheia.user.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import com.zeeyeh.aletheia.user.model.enums.FlagEnums;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户安全信息表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_user_security")
public class UserSecurity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信息Id
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
    private Long id;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 密码
     */
    private String password;

    /**
     * 密码更新时间
     */
    private LocalDateTime passwordUpdatedAt;

    /**
     * 是否验证邮箱
     */
    private FlagEnums emailVerified;

    /**
     * 是否验证手机号
     */
    private FlagEnums mobileVerified;

    /**
     * 是否实名验证
     */
    private FlagEnums realNameVerified;

    /**
     * 连续登录失败次数
     */
    private Integer loginFailCount;

    /**
     * 锁定截止时间
     */
    private LocalDateTime lockedUntil;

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
