package com.example.dcc.config;

import com.example.dcc.DynamicConfigBeanPostProcessor;
import com.example.dcc.api.ConfigCenter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * 动态配置中心自动配置类
 * @author mushan
 */
@AutoConfiguration
public class DccAutoConfiguration {

    @Bean
    public DynamicConfigBeanPostProcessor dynamicConfigBeanPostProcessor(ConfigCenter configCenter) {
        return new DynamicConfigBeanPostProcessor(configCenter);
    }

}