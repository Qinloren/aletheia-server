package com.zeeyeh.aletheia.auth.api;

import com.zeeyeh.aletheia.auth.api.model.dto.UserCreateDto;
import com.zeeyeh.aletheia.auth.api.model.entity.UserInfo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("aletheia-user")
public interface UserApi {

    /**
     * 根据账号获取用户信息
     * @param account 账号
     * @return 用户信息
     */
    @GetMapping("/internal/user/getByAccount")
    UserInfo getByAccount(String account);

    /**
     * 根据手机号获取用户信息
     * @param mobile 手机号
     * @return 用户信息
     */
    @GetMapping("/internal/user/getByMobile")
    UserInfo getByMobile(String mobile);

    /**
     * 根据邮箱获取用户信息
     * @param email 邮箱
     * @return 用户信息
     */
    @GetMapping("/internal/user/getByEmail")
    UserInfo getByEmail(String email);

    /**
     * 创建用户
     *
     * @param createDto 用户创建参数
     * @return 用户ID
     */
    @PostMapping("/user/create")
    Long createUser(@RequestBody UserCreateDto createDto);

    /**
     * 检查用户名是否已存在
     *
     * @param username 用户名
     * @return 是否已存在
     */
    @GetMapping("/user/existsByUsername")
    Boolean existsByUsername(@RequestParam("username") String username);

    /**
     * 检查邮箱是否已存在
     *
     * @param email 邮箱
     * @return 是否已存在
     */
    @GetMapping("/user/existsByEmail")
    Boolean existsByEmail(@RequestParam("email") String email);

    /**
     * 标记邮箱已验证
     *
     * @param userId 用户ID
     */
    @PostMapping("/user/security/markEmailVerified")
    void markEmailVerified(@RequestParam("userId") Long userId);
}
