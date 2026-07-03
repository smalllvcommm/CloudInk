package com.cloudink.backend.utils;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FlowUtils {

    private final Map<String, LimitInfo> limitMap = new ConcurrentHashMap<>();

    private static class LimitInfo {
        int count;
        long expireTime;

        LimitInfo(int count, long expireTime) {
            this.count = count;
            this.expireTime = expireTime;
        }
    }

    public boolean limitOnceUpgradeCheck(String key, int frequency, int baseTime, int upgradeTime) {
        long now = System.currentTimeMillis();
        LimitInfo info = limitMap.get(key);
        
        if (info == null || info.expireTime < now) {
            limitMap.put(key, new LimitInfo(1, now + baseTime * 1000L));
            return true;
        }
        
        if (info.count >= frequency) {
            limitMap.put(key, new LimitInfo(1, now + upgradeTime * 1000L));
            return false;
        }
        
        info.count++;
        return true;
    }

    public boolean limitPeriodCheck(String key, int period, int limit) {
        long now = System.currentTimeMillis();
        LimitInfo info = limitMap.get(key);
        
        if (info == null || info.expireTime < now) {
            limitMap.put(key, new LimitInfo(1, now + period * 1000L));
            return true;
        }
        
        if (info.count >= limit) {
            return false;
        }
        
        info.count++;
        return true;
    }
}