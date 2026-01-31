package com.example.dcc.core;

import com.example.dcc.api.ConfigCenter;

import java.util.ServiceLoader;

/**
 * 配置中心加载器（SPI）
 * @author mushan
 */
public class ConfigCenterLoader {

    private static volatile ConfigCenter configCenter;

    /**
     * 加载配置中心实现
     * @return ConfigCenter 实例
     */
    public static ConfigCenter load() {
        if (configCenter != null) {
            return configCenter;
        }

        synchronized (ConfigCenterLoader.class) {
            if (configCenter != null) {
                return configCenter;
            }

            ServiceLoader<ConfigCenter> loader = ServiceLoader.load(ConfigCenter.class);
            for (ConfigCenter center : loader) {
                configCenter = center;
                break;
            }

            if (configCenter == null) {
                throw new IllegalStateException("No ConfigCenter implementation found. Please add an implementation to the classpath.");
            }

            return configCenter;
        }
    }

}