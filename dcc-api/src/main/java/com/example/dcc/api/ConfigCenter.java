package com.example.dcc.api;

/**
 * 配置中心接口
 * @author mushan
 */
public interface ConfigCenter {

    /**
     * 获取配置值
     * @param key 配置键
     * @return 配置值
     */
    String get(String key);

    /**
     * 更新配置值
     * @param key 配置键
     * @param value 配置值
     */
    void update(String key, String value);

    /**
     * 添加配置变更监听器
     * @param key 配置键
     * @param listener 监听器
     */
    void addListener(String key, ConfigListener listener);

}