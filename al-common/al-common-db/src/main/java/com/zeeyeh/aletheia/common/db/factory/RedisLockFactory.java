package com.zeeyeh.aletheia.common.db.factory;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class RedisLockFactory {
    private final RedisTemplate<String, Object>  redisTemplate;

    /**
     * 尝试获取锁
     * @param key 锁的key
     * @param timeout 锁的超时时间
     * @param unit 时间单位
     * @return 锁的值
     */
    public String tryLock(String key, long timeout, TimeUnit unit) {
        String value = UUID.randomUUID().toString();
        Boolean success = redisTemplate.opsForValue().setIfAbsent(key, value, timeout, unit);
        return Boolean.TRUE.equals(success) ? value : null;
    }

    /**
     * 释放锁
     * @param key 锁的key
     * @param lockValue 锁的值
     */
    public void unlock(String key, String lockValue) {
        Object value = redisTemplate.opsForValue().get(key);
        if (value != null && value.equals(lockValue)) {
            redisTemplate.delete(key);
        }
    }
}
