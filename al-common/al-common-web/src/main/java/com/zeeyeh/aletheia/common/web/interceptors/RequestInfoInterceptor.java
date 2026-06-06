package com.zeeyeh.aletheia.common.web.interceptors;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.HMac;
import cn.hutool.crypto.symmetric.AES;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import com.alibaba.fastjson2.JSON;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.RequestInfo;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.core.utils.IpUtil;
import com.zeeyeh.aletheia.common.web.entity.DeviceFingerprint;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.skywalking.apm.toolkit.trace.TraceContext;
import org.lionsoul.ip2region.service.Config;
import org.lionsoul.ip2region.service.Ip2Region;
import org.springframework.http.HttpHeaders;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

@RequiredArgsConstructor
public class RequestInfoInterceptor implements HandlerInterceptor {

    private final String secret;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String userIdString = request.getHeader("X-User-Id");
        Long userId;
        try {
            userId = Long.parseLong(userIdString);
        } catch (NumberFormatException e) {
            userId = null;
        }
        String userAgentString = request.getHeader(HttpHeaders.USER_AGENT);
        UserAgent userAgent = UserAgentUtil.parse(userAgentString);
        RequestInfo.RequestInfoBuilder requestInfoBuilder = RequestInfo.builder()
                .browserName(userAgent.getBrowser().getName())
                .browserVersion(userAgent.getBrowser().getVersion(userAgentString))
                .browserPlatform(userAgent.getPlatform().getName())
                .browserLanguage(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE))
                .deviceName(userAgent.getOs().getName())
                .deviceVersion(userAgent.getOsVersion());
        DeviceFingerprint fingerprint = parseDeviceFromCookie(request);
//        if (fingerprint == null) {
//            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//            throw new BusinessException(ErrorCode.PARAM_ERROR, "请求不合法");
//        }
//        requestInfoBuilder.deviceId(fingerprint.getDeviceId())
//                .clientType(fingerprint.getClientType())
//                .clientVersion(fingerprint.getClientVersion())
//                .cpuCoreNum(fingerprint.getCpuCoreNum())
//                .deviceMemory(fingerprint.getDeviceMemory());

        String token = request.getHeader(HttpHeaders.AUTHORIZATION);
        String requestId = request.getHeader("X-Request-Id");
        String clientIp = IpUtil.getClientRealIp(request);
        String location = "";
        try {
            Ip2Region ip2Region = Ip2Region.create(Config.custom()
                    .setCachePolicy(Config.VIndexCache)
                    .setSearchers(15)
                    .setXdbFile(new File(System.getProperty("user.dir") + "/ip2region_v4.xdb"))
                    .asV4(), Config.custom()
                    .setCachePolicy(Config.VIndexCache)
                    .setSearchers(15)
                    .setXdbFile(new File(System.getProperty("user.dir") + "/ip2region_v6.xdb"))
                    .asV6());
            location = ip2Region.search(clientIp);
        } catch (Exception ignore) {}
        RequestInfo requestInfo = requestInfoBuilder.userId(userId)
                .token(token)
                .requestId(requestId)
                .traceId(TraceContext.traceId())
                .ip(clientIp)
                .location(location)
                .build();
        RequestInfoHolder.setRequest(requestInfo);
        return true;
    }

    /**
     * 从cookie中解析设备信息
     * @param request HttpServletRequest
     * @return DeviceFingerprint
     */
    private DeviceFingerprint parseDeviceFromCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (StrUtil.equals(cookie.getName(), "_d")) {
                try {
                    String value = cookie.getValue();
                    byte[] decodedHexBytes = HexUtil.decodeHex(value);
                    byte[] decodedBase64Bytes = Arrays.copyOfRange(decodedHexBytes, 10, decodedHexBytes.length);
                    byte[] raw = Base64.decode(decodedBase64Bytes);
                    String decoded = new String(raw, StandardCharsets.UTF_8);
                    String[] parts = decoded.split("\\.", 4);
                    if (parts.length != 4) {
                        return null;
                    }
                    byte[] iv = Base64.decode(parts[0]);
                    String ciphertext = parts[1];
                    String key = parts[2];
                    String hash = parts[3];
                    HMac hMac = SecureUtil.hmacSha256(secret);
                    String actualHmac = hMac.digestBase64(ciphertext, false);
                    if (!StrUtil.equals(hash, actualHmac)) {
                        return null;
                    }
                    AES aes = new AES(Mode.CFB, Padding.ZeroPadding, key.getBytes(), iv);
                    byte[] decrypted = aes.decrypt(Base64.decode(ciphertext));
                    String json = new String(decrypted, StandardCharsets.UTF_8);
                    return JSON.parseObject(json, DeviceFingerprint.class);
                } catch (Exception e) {
                    return null;
                }
            }
        }
        return null;
    }
}
