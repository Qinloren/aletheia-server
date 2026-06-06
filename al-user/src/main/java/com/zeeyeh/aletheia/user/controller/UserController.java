package com.zeeyeh.aletheia.user.controller;

import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.model.dto.UserCreateDto;
import com.zeeyeh.aletheia.user.model.dto.UserPageQueryDto;
import com.zeeyeh.aletheia.user.model.dto.UserProfileUpdateDto;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import com.zeeyeh.aletheia.user.model.vo.UserProfileVo;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import com.zeeyeh.aletheia.user.service.UserProfileService;
import com.zeeyeh.aletheia.user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理接口控制器
 */
@RestController
@RequestMapping("user")
public class UserController {

    private final UserService userService;
    private final UserProfileService userProfileService;

    public UserController(UserService userService, UserProfileService userProfileService) {
        this.userService = userService;
        this.userProfileService = userProfileService;
    }

    /**
     * 创建用户
     *
     * @param createDto 用户创建参数
     * @return 用户ID
     */
    @PostMapping("create")
    public Long createUser(@RequestBody UserCreateDto createDto) {
        return userService.createUser(createDto);
    }

    /**
     * 根据ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    @GetMapping("detailById")
    public UserVo getUserById(@RequestParam("userId") Long userId) {
        return userService.getUserById(userId);
    }

    /**
     * 根据用户名获取用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    @GetMapping("getByUsername")
    public UserVo getUserByUsername(@RequestParam("username") String username) {
        return userService.getUserByUsername(username);
    }

    /**
     * 根据邮箱获取用户信息
     *
     * @param email 邮箱
     * @return 用户信息
     */
    @GetMapping("getByEmail")
    public UserVo getUserByEmail(@RequestParam("email") String email) {
        return userService.getUserByEmail(email);
    }

    /**
     * 根据手机号获取用户信息
     *
     * @param phone 手机号
     * @return 用户信息
     */
    @GetMapping("getByMobile")
    public UserVo getUserByMobile(@RequestParam("phone") String phone) {
        return userService.getUserByMobile(phone);
    }

    /**
     * 根据用户ID列表批量获取用户信息
     *
     * @param userIds 用户ID列表
     * @return 用户信息列表
     */
    @GetMapping("batchGetByIds")
    public List<UserVo> batchGetUserByIds(@RequestParam("userIds") List<Long> userIds) {
        return userService.batchGetUserByIds(userIds);
    }

    /**
     * 分页查询用户列表
     *
     * @param queryDto 查询参数
     * @return 分页结果
     */
    @GetMapping("page")
    public PageResult<UserVo> pageUsers(UserPageQueryDto queryDto) {
        return userService.pageUsers(queryDto);
    }

    /**
     * 检查用户名是否已存在
     *
     * @param username 用户名
     * @return 是否已存在
     */
    @GetMapping("existsByUsername")
    public Boolean existsByUsername(@RequestParam("username") String username) {
        return userService.existsByUsername(username);
    }

    /**
     * 检查邮箱是否已存在
     *
     * @param email 邮箱
     * @return 是否已存在
     */
    @GetMapping("existsByEmail")
    public Boolean existsByEmail(@RequestParam("email") String email) {
        return userService.existsByEmail(email);
    }

    /**
     * 检查手机号是否已存在
     *
     * @param mobile 手机号
     * @return 是否已存在
     */
    @GetMapping("existsByMobile")
    public Boolean existsByMobile(@RequestParam("mobile") String mobile) {
        return userService.existsByMobile(mobile);
    }

    /**
     * 检查用户是否正常
     *
     * @param userId 用户ID
     * @return 是否正常
     */
    @GetMapping("checkNormal")
    public Boolean checkUserNormal(@RequestParam("userId") Long userId) {
        return userService.checkUserNormal(userId);
    }

    /**
     * 更新用户最后登录信息
     *
     * @param userId  用户ID
     * @param loginIp 登录IP
     */
    @PostMapping("updateLastLogin")
    public void updateLastLoginInfo(@RequestParam("userId") Long userId,
                                     @RequestParam("loginIp") String loginIp) {
        userService.updateLastLoginInfo(userId, loginIp);
    }

    /**
     * 更新用户状态
     *
     * @param userId 用户ID
     * @param status 用户状态
     */
    @PostMapping("updateStatus")
    public void updateUserStatus(@RequestParam("userId") Long userId,
                                  @RequestParam("status") Integer status) {
        userService.updateUserStatus(userId, UserStatus.of(status));
    }

    /**
     * 更新用户邮箱
     *
     * @param userId 用户ID
     * @param email 邮箱
     */
    @PostMapping("updateEmail")
    public void updateUserEmail(@RequestParam("userId") Long userId,
                                  @RequestParam("email") String email) {
        userService.updateUserEmail(userId, email);
    }

    /**
     * 更新用户手机号
     *
     * @param userId 用户ID
     * @param mobile 手机号
     */
    @PostMapping("updateMobile")
    public void updateUserMobile(@RequestParam("userId") Long userId,
                                  @RequestParam("mobile") String mobile) {
        userService.updateUserMobile(userId, mobile);
    }

    /**
     * 绑定邮箱
     *
     * @param userId 用户ID
     * @param email 邮箱
     */
    @PostMapping("bindEmail")
    public void bindEmail(@RequestParam("userId") Long userId,
                          @RequestParam("email") String email) {
        userService.bindEmail(userId, email);
    }

    /**
     * 解绑邮箱
     *
     * @param userId 用户ID
     */
    @PostMapping("unbindEmail")
    public void unbindEmail(@RequestParam("userId") Long userId) {
        userService.unbindEmail(userId);
    }

    /**
     * 绑定手机号
     *
     * @param userId 用户ID
     * @param mobile 手机号
     */
    @PostMapping("bindMobile")
    public void bindMobile(@RequestParam("userId") Long userId,
                           @RequestParam("mobile") String mobile) {
        userService.bindMobile(userId, mobile);
    }

    /**
     * 解绑手机号
     *
     * @param userId 用户ID
     */
    @PostMapping("unbindMobile")
    public void unbindMobile(@RequestParam("userId") Long userId) {
        userService.unbindMobile(userId);
    }

    /**
     * 获取用户资料
     *
     * @param userId 用户ID
     * @return 用户资料
     */
    @GetMapping("profile")
    public UserProfileVo getUserProfile(@RequestParam("userId") Long userId) {
        return userProfileService.getProfileById(userId);
    }

    /**
     * 更新用户资料
     *
     * @param updateDto 更新参数
     */
    @PostMapping("updateProfile")
    public void updateUserProfile(@RequestParam("userId") Long userId, @RequestBody UserProfileUpdateDto updateDto) {
        userProfileService.updateProfile(userId, updateDto);
    }
}
