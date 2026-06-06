package com.zeeyeh.aletheia.notice.api;

import com.zeeyeh.aletheia.notice.api.vo.ConfigVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * 配置管理API
 */
@FeignClient("aletheia-config")
public interface ConfigApi {

    /**
     * 获取配置详情
     * @param id 配置Id
     * @return 配置详情
     */
    @GetMapping("detailById")
    ConfigVo detailById(@RequestParam("id") Long id);

    /**
     * 获取配置详情
     * @param key 配置key
     * @return 配置详情
     */
    @GetMapping("detailByKey")
    ConfigVo detailByKey(@RequestParam("key") String key);

    /**
     * 批量获取配置详情
     * @param keys 配置key列表
     * @return 配置详情列表
     */
    @GetMapping("listByKeys")
    Map<String, ConfigVo> listKeys(@RequestParam("keys") List<String> keys);
}
