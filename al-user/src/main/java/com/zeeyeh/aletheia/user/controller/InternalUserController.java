package com.zeeyeh.aletheia.user.controller;

import com.zeeyeh.aletheia.user.model.vo.InternalUserInfoVo;
import com.zeeyeh.aletheia.user.service.InternalUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 服务内部用户管理接口
 */
@RestController
@RequestMapping("internal/user")
@RequiredArgsConstructor
public class InternalUserController {
    private final InternalUserService internalUserService;

    /**
     * 根据账号获取用户信息
     * @param account 账号
     * @return 用户信息
     */
    @GetMapping("getByAccount")
    public InternalUserInfoVo getByAccount(String account) {
        return internalUserService.byAccount(account);
    }

    /**
     * 根据手机号获取用户信息
     * @param mobile 手机号
     * @return 用户信息
     */
    @GetMapping("getByMobile")
    public InternalUserInfoVo getByMobile(String mobile) {
        return internalUserService.byMobile(mobile);
    }

    /**
     * 根据邮箱获取用户信息
     * @param email 邮箱
     * @return 用户信息
     */
    @GetMapping("getByEmail")
    public InternalUserInfoVo getByEmail(String email) {
        return internalUserService.byEmail(email);
    }
}
