package com.zeeyeh.aletheia.user.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.user.model.entity.UserSecurity;
import com.zeeyeh.aletheia.user.model.vo.UserSecurityVo;

/**
 * 用户安全信息表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserSecurityService extends IService<UserSecurity> {

    /**
     * 初始化用户安全信息
     * @param userId 用户Id
     * @param password 密码
     */
    void initSecurity(Long userId, String password);

    /**
     * 根据用户Id获取用户安全信息
     * @param userId 用户Id
     * @return 用户安全信息
     */
    UserSecurityVo getSecurityByUserId(Long userId);

    /**
     * 修改密码
     * @param userId 用户Id
     * @param password 密码
     * @param code 验证码
     */
    void changePassword(Long userId, String oldPassword, String password, String code);

    /**
     * 标记邮箱已验证
     * @param userId 用户Id
     */
    void markEmailVerified(Long userId);

    /**
     * 标记手机已验证
     * @param userId 用户Id
     */
    void markMobileVerified(Long userId);

    /**
     * 更新登录错误次数
     * @param userId 用户Id
     * @param loginFailCount 登录错误次数
     */
    void updateLoginFailCount(long userId, int loginFailCount);

    /**
     * 增加登录失败次数
     * @param userId 用户Id
     * @param delta 增加的次数
     */
    void increaseLoginFailCount(Long userId, int delta);

    /**
     * 清空登录失败次数
     * @param userId 用户Id
     */
    void clearLoginFailCount(Long userId);

    /**
     * 解锁用户
     * @param userId 用户Id
     */
    void unlockUser(Long userId);

    /**
     * 判断用户是否被锁定
     * @param userId 用户Id
     * @return 是否被锁定
     */
    Boolean isLocked(Long userId);
}
