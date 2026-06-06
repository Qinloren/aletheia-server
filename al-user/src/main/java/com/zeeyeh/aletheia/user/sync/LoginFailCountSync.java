package com.zeeyeh.aletheia.user.sync;

import cn.hutool.core.collection.CollUtil;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.service.UserSecurityService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.SimpleAsyncTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/**
 * 登录失败次数同步定时任务
 */
@Component
@RefreshScope
public class LoginFailCountSync {

    private static final Log log = LogFactory.getLog(LoginFailCountSync.class);
    private final TaskScheduler taskScheduler;
    private final RedisTemplate<String, Object> redisTemplate;
    private final UserSecurityService userSecurityService;
    private ScheduledFuture<?> future;
    @Value("${aletheia.sync.cron.save_login_failed_count}")
    private String cronExpression;

    public LoginFailCountSync(TaskScheduler taskScheduler, RedisTemplate<String, Object> redisTemplate, UserSecurityService userSecurityService) {
        this.taskScheduler = taskScheduler;
        this.redisTemplate = redisTemplate;
        this.userSecurityService = userSecurityService;
    }

    /**
     * 每5分钟执行持久化登录错误信息
     */
    @PostConstruct
    public void syncLoginFailPersistence() {
        Runnable task = () -> {
            log.info("[LoginFailCount Sync] 任务开始");
            String cacheKey = UserCacheKeys.loginFailAllKey();
            Set<String> keys = redisTemplate.keys(cacheKey);
            if (CollUtil.isEmpty(keys)) {
                return;
            }
            for (String key : keys) {
                String userIdString = key.substring(UserCacheKeys.LOGIN_FAIL.length());
                long userId = Long.parseLong(userIdString);
                Object value = redisTemplate.opsForValue().get(key);
                if (value == null) {
                    continue;
                }
                int loginFailCount = Integer.parseInt(String.valueOf(value));
                userSecurityService.updateLoginFailCount(userId, loginFailCount);
            }
            log.info("[LoginFailCount Sync] 执行完成");
        };
        future = taskScheduler.schedule(task, new CronTrigger(cronExpression));
    }

    @PreDestroy
    public void destroy() {
        future.cancel(true);
        log.info("[LoginFailCount Sync] 任务结束");
    }
}
