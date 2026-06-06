package com.zeeyeh.aletheia.auth.model.dto;

import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 登录请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 登录类型
     */
    private LoginType type;

    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;

    /**
     * 验证码
     */
    private String code;
}
