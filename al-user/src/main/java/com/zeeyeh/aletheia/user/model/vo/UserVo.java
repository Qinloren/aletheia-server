package com.zeeyeh.aletheia.user.model.vo;

import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = User.class)
public class UserVo {

    /**
     * 用户Id
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 状态：0-禁用，1-正常，2-冻结，3-注销
     */
    private UserStatus status;

    /**
     * 注册来源
     */
    private String registerSource;

    /**
     * 注册Ip
     */
    private String registerIp;

    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginAt;

    /**
     * 最后登录Ip
     */
    private String lastLoginIp;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
