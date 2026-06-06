package com.zeeyeh.aletheia.config.listener;

import com.zeeyeh.aletheia.config.event.ConfigChangedEvent;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogCreateDto;
import com.zeeyeh.aletheia.config.service.ConfigLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * 配置历史监听器
 */
@Component
@RequiredArgsConstructor
public class ConfigLogListener {

    private final ConfigLogService configLogService;

    @TransactionalEventListener
    public void onConfigChanged(ConfigChangedEvent event) {
        configLogService.createConfigLog(ConfigLogCreateDto.builder()
                        .configId(event.getConfigId())
                        .configKey(event.getConfigKey())
                        .oldValue(event.getOldValue())
                        .newValue(event.getNewValue())
                        .reason(event.getReason())
                .build(),
                event.getChangedBy(),
                event.getClientIp());
    }
}
