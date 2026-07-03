package com.cloudink.backend.utils;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class FlowUtils {

    @Resource
    StringRedisTemplate template;

    public boolean limitOnceUpgradeCheck(String key, int frequency, int baseTime, int upgradeTime) {
        String current = template.opsForValue().get(key);
        if (current == null) {
            template.opsForValue().set(key, "1", baseTime, TimeUnit.SECONDS);
            return true;
        }
        int count = Integer.parseInt(current);
        if (count >= frequency) {
            template.opsForValue().set(key, "1", upgradeTime, TimeUnit.SECONDS);
            return false;
        }
        template.opsForValue().increment(key);
        return true;
    }

    public boolean limitPeriodCheck(String key, int period, int limit) {
        String current = template.opsForValue().get(key);
        if (current == null) {
            template.opsForValue().set(key, "1", period, TimeUnit.SECONDS);
            return true;
        }
        int count = Integer.parseInt(current);
        if (count >= limit) {
            return false;
        }
        template.opsForValue().increment(key);
        return true;
    }
}