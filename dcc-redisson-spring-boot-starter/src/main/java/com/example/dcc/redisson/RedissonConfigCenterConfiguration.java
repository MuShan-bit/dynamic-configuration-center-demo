package com.example.dcc.redisson;

import com.example.dcc.redisson.properties.DccRedissonProperties;
import org.redisson.api.RedissonClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Redisson 配置中心配置类
 * 只有在 RedissonClient 存在且启用时才创建 RedissonConfigCenter
 *
 * @author mushan
 */
@Configuration
@ConditionalOnClass({RedissonClient.class, DccRedissonProperties.class})
public class RedissonConfigCenterConfiguration {

    @Bean
    @ConditionalOnMissingBean(RedissonConfigCenter.class)
    public RedissonConfigCenter redissonConfigCenter(RedissonClient redissonClient) {
        return new RedissonConfigCenter(redissonClient);
    }

}