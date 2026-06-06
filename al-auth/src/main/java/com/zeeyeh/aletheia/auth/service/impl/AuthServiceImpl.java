package com.zeeyeh.aletheia.auth.service.impl;

import cn.hutool.core.util.StrUtil;
import com.zeeyeh.aletheia.auth.api.ConfigApi;
import com.zeeyeh.aletheia.auth.api.NoticeApi;
import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.api.model.dto.UserCreateDto;
import com.zeeyeh.aletheia.auth.api.model.entity.NoticeMessageEvent;
import com.zeeyeh.aletheia.auth.api.model.vo.ConfigVo;
import com.zeeyeh.aletheia.auth.dispatcher.LoginDispatcher;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.RegisterRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.RoleCreateDto;
import com.zeeyeh.aletheia.auth.model.dto.SendCodeDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.model.vo.RoleVo;
import com.zeeyeh.aletheia.auth.service.*;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {
    private final VerificationCodeService verificationCodeService;
    private final ConfigApi configApi;
    private final LoginDispatcher loginDispatcher;
    private final UserApi userApi;
    private final RoleService roleService;
    private final UserRoleService userRoleService;
    private final EmailVerificationService emailVerificationService;
    private final NoticeApi noticeApi;

    public AuthServiceImpl(VerificationCodeService verificationCodeService, @Qualifier("com.zeeyeh.aletheia.auth.api.ConfigApi") ConfigApi configApi, LoginDispatcher loginDispatcher, UserApi userApi, RoleService roleService, UserRoleService userRoleService, EmailVerificationService emailVerificationService, NoticeApi noticeApi) {
        this.verificationCodeService = verificationCodeService;
        this.configApi = configApi;
        this.loginDispatcher = loginDispatcher;
        this.userApi = userApi;
        this.roleService = roleService;
        this.userRoleService = userRoleService;
        this.emailVerificationService = emailVerificationService;
        this.noticeApi = noticeApi;
    }

    @Override
    public void sendCode(SendCodeDto codeDto) {
        String templateCodeConfigKey;
        if (StrUtil.equals(codeDto.getChannel().toLowerCase(), "email")) {
            templateCodeConfigKey = "email.code.template_id";
        } else if (StrUtil.equals(codeDto.getChannel().toLowerCase(), "sms")) {
            templateCodeConfigKey = "sms.code.template_id";
        } else {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "不支持的通知渠道");
        }
        ConfigVo templateCodeConfig = configApi.detailByKey(templateCodeConfigKey);
        verificationCodeService.send(
                codeDto.getBusinessType(),
                codeDto.getChannel(),
                codeDto.getReceiver(),
                templateCodeConfig.getValue(),
                null
        );
    }

    @Override
    public LoginResultVo login(LoginRequestDto requestDto) {
        return loginDispatcher.dispatch(requestDto);
    }

    @Override
    public void register(RegisterRequestDto requestDto) {
        if (userApi.existsByUsername(requestDto.getUsername())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "用户名已存在");
        }
        if (userApi.existsByEmail(requestDto.getEmail())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "邮箱已存在");
        }
        Long userId = userApi.createUser(UserCreateDto.builder()
                        .username(requestDto.getUsername())
                        .email(requestDto.getEmail())
                        .password(requestDto.getPassword())
                        .nickname(requestDto.getNickname())
                        .registerSource(RequestInfoHolder.getRequestInfo().getClientType().toString())
                        .registerIp(RequestInfoHolder.getClientIp())
                .build());
        ConfigVo roleIdConfig = configApi.detailByKey("user.register.default_role_id");
        RoleVo roleById = roleService.getRoleById(Long.valueOf(roleIdConfig.getValue()));
        if (roleById == null) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "默认角色不存在");
        }
        userRoleService.bindRole(userId, roleById.getId());
        String verifyLink = emailVerificationService.generateVerificationCode(userId);
        ConfigVo configVo = configApi.detailByKey("email.verify.template_id");
        noticeApi.sendNotice(NoticeMessageEvent.builder()
                .businessType("邮箱验证")
                .channel("email")
                .receiver(requestDto.getEmail())
                .params(Map.of("verifyLink", verifyLink))
                .templateCode(configVo.getValue())
                .eventId(UUID.randomUUID().toString())
                .traceId(RequestInfoHolder.getRequestInfo().getTraceId())
                .userId(userId)
                .build());
    }
}
