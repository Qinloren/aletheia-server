package com.zeeyeh.aletheia.user.controller;

import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.user.model.vo.UserSecurityVo;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import com.zeeyeh.aletheia.user.service.UserSecurityService;
import com.zeeyeh.aletheia.user.service.UserService;
import com.zeeyeh.aletheia.user.service.UserVerifyService;
import org.springframework.web.bind.annotation.*;

/**
 * 用户安全管理接口控制器
 */
@RestController
@RequestMapping("user/security")
public class UserSecurityController {

    private final UserSecurityService userSecurityService;
    private final UserVerifyService userVerifyService;
    private final UserService userService;

    public UserSecurityController(UserSecurityService userSecurityService, UserService userService, UserVerifyService userVerifyService) {
        this.userSecurityService = userSecurityService;
        this.userVerifyService = userVerifyService;
        this.userService = userService;
    }

    /**
     * 初始化用户安全信息
     *
     * @param userId   用户ID
     * @param password 初始密码
     */
    @PostMapping("init")
    public void initSecurity(@RequestParam("userId") Long userId,
                              @RequestParam("password") String password) {
        userSecurityService.initSecurity(userId, password);
    }

    /**
     * 获取用户安全信息
     *
     * @param userId 用户ID
     * @return 安全信息
     */
    @GetMapping("detail")
    public UserSecurityVo getSecurityDetail(@RequestParam("userId") Long userId) {
        return userSecurityService.getSecurityByUserId(userId);
    }

    /**
     * 修改密码
     *
     * @param userId  用户ID
     * @param oldPassword 旧密码
     * @param password 新密码
     * @param code    验证码
     */
    @PostMapping("changePassword")
    public void changePassword(@RequestParam("userId") Long userId,
                                @RequestParam("oldPassword") String oldPassword,
                                @RequestParam("password") String password,
                                @RequestParam("code") String code) {
        UserVo userVo = userService.getUserById(userId);
        String email = userVo.getEmail();
        userVerifyService.verifyEmailCode(userId, email, code);
        userSecurityService.changePassword(userId, oldPassword, password, code);
    }

    /**
     * 标记邮箱已验证
     *
     * @param userId 用户ID
     */
    @PostMapping("markEmailVerified")
    public void markEmailVerified(@RequestParam("userId") Long userId) {
        userSecurityService.markEmailVerified(userId);
    }

    /**
     * 标记手机已验证
     *
     * @param userId 用户ID
     */
    @PostMapping("markMobileVerified")
    public void markMobileVerified(@RequestParam("userId") Long userId) {
        userSecurityService.markMobileVerified(userId);
    }

    /**
     * 更新登录错误次数
     *
     * @param userId           用户ID
     * @param loginFailCount   登录错误次数
     */
    @PostMapping("updateLoginFailCount")
    public void updateLoginFailCount(@RequestParam("userId") Long userId,
                                      @RequestParam("loginFailCount") int loginFailCount) {
        userSecurityService.updateLoginFailCount(userId, loginFailCount);
    }

    /**
     * 增加登录失败次数
     *
     * @param userId 用户ID
     * @param delta  增加的次数
     */
    @PostMapping("increaseLoginFailCount")
    public void increaseLoginFailCount(@RequestParam("userId") Long userId,
                                       @RequestParam("delta") int delta) {
        userSecurityService.increaseLoginFailCount(userId, delta);
    }

    /**
     * 清空登录失败次数
     *
     * @param userId 用户ID
     */
    @PostMapping("clearLoginFailCount")
    public void clearLoginFailCount(@RequestParam("userId") Long userId) {
        userSecurityService.clearLoginFailCount(userId);
    }

    /**
     * 解锁用户
     *
     * @param userId 用户ID
     */
    @PostMapping("unlock")
    public void unlockUser(@RequestParam("userId") Long userId) {
        userSecurityService.unlockUser(userId);
    }

    /**
     * 判断用户是否被锁定
     *
     * @param userId 用户ID
     * @return 是否被锁定
     */
    @GetMapping("isLocked")
    public Boolean isUserLocked(@RequestParam("userId") Long userId) {
        return userSecurityService.isLocked(userId);
    }

    /**
     * 发送重置密码邮件
     *
     * @param email 邮箱
     */
    @PostMapping("sendResetPasswordEmail")
    public void sendResetPasswordEmail(@RequestParam("email") String email) {
//        userSecurityService.sendResetPasswordEmail(email);
        userVerifyService.sendEmailCode(
                RequestInfoHolder.getUserId(),
                email,
                "重置密码"
        );
    }

    /**
     * 通过令牌重置密码
     *
     * @param code  重置密码验证码
     * @param password 新密码
     */
    @PostMapping("resetPasswordByToken")
    public void resetPasswordByToken(@RequestParam("code") String code,
                                      @RequestParam("oldPassword") String oldPassword,
                                      @RequestParam("password") String password) {
        userSecurityService.changePassword(
                RequestInfoHolder.getUserId(),
                oldPassword,
                password,
                code
        );
    }

    /**
     * 发送验证邮件
     *
     * @param email 邮箱
     */
    @PostMapping("sendVerifyEmail")
    public void sendVerifyEmail(@RequestParam("email") String email) {
        Long userId = RequestInfoHolder.getUserId();
        userVerifyService.sendEmailCode(userId, email, "邮箱验证");
    }

    /**
     * 发送手机验证码
     *
     * @param mobile 手机号
     */
    @PostMapping("sendVerifySms")
    public void sendVerifySms(@RequestParam("mobile") String mobile) {
        Long userId = RequestInfoHolder.getUserId();
        userVerifyService.sendSmsCode(userId, mobile, "手机验证");
    }
}
