package com.example.dcc.redisson;

import com.example.dcc.api.ConfigCenter;
import com.example.dcc.api.ConfigListener;
import org.redisson.api.RBucket;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 基于 Redisson 的配置中心实现
 * @author mushan
 */
public class RedissonConfigCenter implements ConfigCenter {

    private final RedissonClient redisson;
    private final Map<String, String> localCache = new ConcurrentHashMap<>();

    public RedissonConfigCenter(RedissonClient redisson) {
        this.redisson = redisson;
    }

    @Override
    public String get(String key) {
        String cachedValue = localCache.get(key);
        if (cachedValue != null) {
            return cachedValue;
        }

        RBucket<String> bucket = redisson.getBucket("dcc:config:" + key);
        String value = bucket.get();

        if (value != null) {
            localCache.put(key, value);
            return value;
        }

        return null;
    }

    @Override
    public void update(String key, String value) {
        RBucket<String> bucket = redisson.getBucket("dcc:config:" + key);
        bucket.set(value);

        localCache.put(key, value);

        RTopic topic = redisson.getTopic("dcc:topic:" + key);
        topic.publish(value);
    }

    @Override
    public void addListener(String key, ConfigListener listener) {
        RTopic topic = redisson.getTopic("dcc:topic:" + key);

        topic.addListener(String.class, (channel, msg) -> {
            localCache.put(key, msg);
            listener.onChange(msg);
        });
    }

}