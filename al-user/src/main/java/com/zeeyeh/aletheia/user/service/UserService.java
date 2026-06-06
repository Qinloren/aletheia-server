package com.zeeyeh.aletheia.user.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.model.dto.UserCreateDto;
import com.zeeyeh.aletheia.user.model.dto.UserPageQueryDto;
import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import com.zeeyeh.aletheia.user.model.vo.UserVo;

import java.util.List;

/**
 * 用户表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface UserService extends IService<User> {

    /**
     * 创建用户
     * @param createDto 创建用户参数
     * @return 用户ID
     */
    Long createUser(UserCreateDto createDto);

    /**
     * 根据Id获取用户信息
     * @param userId 用户ID
     * @return 用户信息
     */
    UserVo getUserById(Long userId);

    /**
     * 根据用户名获取用户信息
     * @param username 用户名
     * @return 用户信息
     */
    UserVo getUserByUsername(String username);

    /**
     * 根据邮箱获取用户信息
     * @param email 邮箱
     * @return 用户信息
     */
    UserVo getUserByEmail(String email);

    /**
     * 根据手机号获取用户信息
     * @param phone 手机号
     * @return 用户信息
     */
    UserVo getUserByMobile(String phone);

    /**
     * 根据用户ID列表批量获取用户信息
     * @param userIds 用户ID列表
     * @return 用户信息列表
     */
    List<UserVo> batchGetUserByIds(List<Long> userIds);

    /**
     * 分页查询用户
     * @param queryDto 查询参数
     * @return 用户列表
     */
    PageResult<UserVo> pageUsers(UserPageQueryDto queryDto);

    /**
     * 检查用户名是否已存在
      * @param username 用户名
      * @return 用户名是否已存在
     */
    Boolean existsByUsername(String username);

    /**
     * 检查邮箱是否已存在
     * @param email 邮箱
     * @return 邮箱是否已存在
     */
    Boolean existsByEmail(String email);

    /**
     * 检查手机号是否已存在
     * @param mobile 手机号
     * @return 手机号是否已存在
     */
    Boolean existsByMobile(String mobile);

    /**
     * 检查用户是否正常
     * @param userId 用户ID
     * @return 用户是否正常
     */
    Boolean checkUserNormal(Long userId);

    /**
     * 更新用户最后登录信息
     * @param userId 用户ID
     * @param loginIp 登录IP
     */
    void updateLastLoginInfo(Long userId, String loginIp);

    /**
     * 更新用户状态
     * @param userId 用户ID
     * @param status 用户状态
     */
    void updateUserStatus(Long userId, UserStatus status);

    /**
     * 更新用户邮箱
     * @param userId 用户ID
     * @param email 邮箱
     */
    void updateUserEmail(Long userId, String email);

    /**
     * 更新用户手机
     * @param userId 用户Id
     * @param mobile 手机
     */
    void updateUserMobile(Long userId, String mobile);

    /**
     * 绑定邮箱
     * @param userId 用户Id
     * @param email 邮箱
     */
    void bindEmail(Long userId, String email);

    /**
     * 解绑邮箱
     * @param userId 用户Id
     */
    void unbindEmail(Long userId);

    /**
     * 绑定手机
     * @param userId 用户Id
     * @param mobile 手机
     */
    void bindMobile(Long userId, String mobile);

    /**
     * 解绑手机
     * @param userId 用户Id
     */
    void unbindMobile(Long userId);
}
