package com.zeeyeh.aletheia.auth.strategy;

import com.alibaba.fastjson2.JSON;
import com.zeeyeh.aletheia.auth.api.model.entity.UserInfo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserInfoVo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserProfileVo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserSecurityVo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserVo;
import com.zeeyeh.aletheia.auth.config.SecurityConfigurationProperties;
import com.zeeyeh.aletheia.auth.model.entity.DeviceSession;
import com.zeeyeh.aletheia.auth.model.entity.LoginCacheKeys;
import com.zeeyeh.aletheia.auth.model.entity.LoginSession;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import com.zeeyeh.aletheia.common.core.context.RequestInfo;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.entity.TokenPair;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import io.github.linpeilie.Converter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;

import java.time.ZoneId;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * 登录策略
 */
@RequiredArgsConstructor
public abstract class LoginStrategy {

    private final UserRoleService userRoleService;
    private final RedisTemplate<String, Object> redisTemplate;
    private final SecurityConfigurationProperties securityConfigurationProperties;
    private final Converter converter;

//    @Value("${aletheia.security.login-ttl:7200}")
//    private long loginTtl;
//    @Value("${aletheia.security.rem-me-ttl:604800}")
//    private long refreshTtl;

    /**
     * 前置校验逻辑
     * @param requestDto 登录请求参数
     * @return 是否通过校验
     */
    protected boolean preValidate(LoginRequestDto requestDto) {
        return true;
    }

    /**
     * 登录
     * @param requestDto 登录请求参数
     * @return 登录结果
     */
    public abstract LoginResultVo doLogin(LoginRequestDto requestDto);

    /**
     * 登录后处理逻辑
     * @param requestDto 登录请求参数
     * @param resultVo 登录结果
     */
    protected void postProcess(LoginRequestDto requestDto, LoginResultVo resultVo) {
        UserInfoVo userInfo = resultVo.getUserInfo();
        Set<Long> roles = userRoleService.getRoles(userInfo.getUser().getId());
        this.createTokenToRedis(
                resultVo,
                userInfo,
                redisTemplate,
                JSON.toJSONString(roles),
                securityConfigurationProperties.getLoginTtl(),
                securityConfigurationProperties.getRemMeTtl()
        );
    }

    /**
     * 支持的登录类型
     * @return 登录类型
     */
    public abstract LoginType supportType();

    /**
     * 登录
     * @param requestDto 登录请求参数
     * @return 登录结果
     */
    public final LoginResultVo login(LoginRequestDto requestDto) {
        boolean isPass = preValidate(requestDto);
        if (!isPass) {
            return LoginResultVo.builder().build();
        }
        LoginResultVo resultVo = doLogin(requestDto);
        postProcess(requestDto, resultVo);
        return resultVo;
    }


    /**
     * 创建令牌并存储到Redis
     * @param resultVo 登录结果
     * @param userInfo 用户信息
     * @param redisTemplate Redis模板
     * @param roles 角色
     * @param loginTtl 登录令牌有效期
     * @param refreshTtl 刷新令牌有效期
     */
    protected void createTokenToRedis(LoginResultVo resultVo, UserInfoVo userInfo, RedisTemplate<String, Object> redisTemplate, String roles, Long loginTtl, Long refreshTtl) {
        String accessTokenKey = LoginCacheKeys.accessTokenKey(resultVo.getAccessToken());
        String refreshTokenKey = LoginCacheKeys.refreshTokenKey(resultVo.getRefreshToken());
        RequestInfo requestInfo = RequestInfoHolder.getRequestInfo();
        long loginTime = userInfo.getUser().getLastLoginAt().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        LoginSession loginSession = LoginSession.builder()
                .userId(userInfo.getUser().getId())
                .username(userInfo.getUser().getUsername())
                .nickname(userInfo.getProfile().getNickname())
                .avatar(userInfo.getProfile().getAvatar())
                .status(userInfo.getUser().getStatus().getCode())
                .role(roles)
                .loginTime(loginTime)
                .deviceId(requestInfo.getDeviceId())
                .build();
        DeviceSession deviceSession = DeviceSession.builder()
                .accessToken(resultVo.getAccessToken())
                .refreshToken(resultVo.getRefreshToken())
                .clientType(requestInfo.getClientType())
                .clientVersion(requestInfo.getClientVersion())
                .browserName(requestInfo.getBrowserName())
                .browserLanguage(requestInfo.getBrowserLanguage())
                .browserVersion(requestInfo.getBrowserVersion())
                .browserPlatform(requestInfo.getBrowserPlatform())
                .deviceName(requestInfo.getDeviceName())
                .deviceVersion(requestInfo.getDeviceVersion())
                .cpuCoreNum(requestInfo.getCpuCoreNum())
                .deviceMemory(requestInfo.getDeviceMemory())
                .loginIp(requestInfo.getIp())
                .loginTime(loginTime)
                .loginLocation(requestInfo.getLocation())
                .build();
        redisTemplate.opsForValue().set(accessTokenKey, loginSession, loginTtl, TimeUnit.SECONDS);
        redisTemplate.opsForValue().set(refreshTokenKey, userInfo.getUser().getId(), refreshTtl, TimeUnit.SECONDS);
        String userTokenKey = LoginCacheKeys.userTokenKey(userInfo.getUser().getId());
        redisTemplate.opsForHash().put(userTokenKey, requestInfo.getDeviceId(), JSON.toJSONString(deviceSession));
    }


    /**
     * 构建登录结果
     * @param userInfo 用户信息
     * @return 登录结果
     */
    protected LoginResultVo buildLoginResultVo(TokenPair tokenPair, UserInfo userInfo) {
        String accessToken = tokenPair.getAccessToken();
        String refreshToken = tokenPair.getRefreshToken();
        return buildLoginResultVo(accessToken, refreshToken, userInfo);
    }

    /**
     * 构建登录结果
     * @param accessToken 访问令牌
     * @param refreshToken 刷新令牌
     * @param userInfo 用户信息
     * @return 登录结果
     */
    protected LoginResultVo buildLoginResultVo(String accessToken, String refreshToken, UserInfo userInfo) {
        UserInfoVo userInfoVo = buildUserInfoVo(userInfo);
        return LoginResultVo.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userInfo(userInfoVo)
                .build();
    }

    /**
     * 构建用户信息
     * @param userInfo 用户信息
     * @return 用户信息
     */
    protected UserInfoVo buildUserInfoVo(UserInfo userInfo) {
        UserVo userVo = converter.convert(userInfo.getUser(), UserVo.class);
        UserProfileVo profileVo = converter.convert(userInfo.getProfile(), UserProfileVo.class);
        UserSecurityVo securityVo = converter.convert(userInfo.getSecurity(), UserSecurityVo.class);
        return UserInfoVo.builder()
                .user(userVo)
                .profile(profileVo)
                .security(securityVo)
                .build();
    }
}
