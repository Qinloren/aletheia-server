package com.zeeyeh.aletheia.auth.api.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户基本信息
     */
    private UserVo user;

    /**
     * 用户资料
     */
    private UserProfileVo profile;

    /**
     * 用户安全信息
     */
    private UserSecurityVo security;
}
