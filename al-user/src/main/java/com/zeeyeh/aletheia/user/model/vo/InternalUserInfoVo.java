package com.zeeyeh.aletheia.user.model.vo;

import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.entity.UserProfile;
import com.zeeyeh.aletheia.user.model.entity.UserSecurity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 内部用户信息响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternalUserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户基本信息
     */
    private User user;

    /**
     * 用户资料
     */
    private UserProfile profile;

    /**
     * 用户安全信息
     */
    private UserSecurity security;
}
