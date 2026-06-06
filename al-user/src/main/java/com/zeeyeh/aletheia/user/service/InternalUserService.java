package com.zeeyeh.aletheia.user.service;

import com.zeeyeh.aletheia.user.model.vo.InternalUserInfoVo;

/**
 * 内部用户服务接口
 */
public interface InternalUserService {

    /**
     * 根据账号查询用户
     * @param account 账号
     * @return 用户信息
     */
    InternalUserInfoVo byAccount(String account);

    /**
     * 根据手机号查询用户
     * @param mobile 手机号
     * @return 用户信息
     */
    InternalUserInfoVo byMobile(String mobile);

    /**
     * 根据邮箱查询用户
     * @param email 邮箱
     * @return 用户信息
     */
    InternalUserInfoVo byEmail(String email);
}
