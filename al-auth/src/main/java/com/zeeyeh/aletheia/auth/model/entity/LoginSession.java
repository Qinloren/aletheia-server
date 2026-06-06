package com.zeeyeh.aletheia.auth.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录用户信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginSession {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 用户状态
     */
    private Integer status;

    /**
     * 角色
     */
    private String role;

    /**
     * 登录时间
     */
    private Long loginTime;

    /**
     * 设备Id
     */
    private String deviceId;
}
