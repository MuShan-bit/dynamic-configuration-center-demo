package com.example.dcc.redisson.autoconfigure;

import com.example.dcc.redisson.properties.DccRedissonProperties;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author mushan
 */
@Configuration
@EnableConfigurationProperties(DccRedissonProperties.class)
public class DccRedissonAutoConfiguration {


    @Bean(destroyMethod = "shutdown")
    @ConditionalOnMissingBean(RedissonClient.class)
    public RedissonClient redissonClient(DccRedissonProperties props) {
        Config config = new Config();
        switch (props.getMode()) {
            case "cluster" -> {
                config.setPassword(props.getPassword()).useClusterServers()
                        .addNodeAddress(props.getNodeAddresses().toArray(String[]::new));
            }
            case "sentinel" -> {
                config.setPassword(props.getPassword())
                        .useSentinelServers()
                        .addSentinelAddress(props.getNodeAddresses().toArray(String[]::new));
            }
            default -> {
                config.setPassword(props.getPassword())
                        .useSingleServer()
                        .setAddress(props.getAddress())
                        .setDatabase(props.getDatabase());
            }
        }
        return Redisson.create(config);
    }
}
