package com.zeeyeh.aletheia.auth.api.model.vo;

import com.zeeyeh.aletheia.auth.api.model.entity.UserSecurity;
import com.zeeyeh.aletheia.common.db.enums.FlagEnums;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户安全信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = UserSecurity.class)
public class UserSecurityVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信息Id
     */
    private Long id;

    /**
     * 用户Id
     */
    private Long userId;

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
}
