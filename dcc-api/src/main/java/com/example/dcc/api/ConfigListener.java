package com.example.dcc.api;

/**
 * 配置变更监听器接口
 * @author mushan
 */
@FunctionalInterface
public interface ConfigListener {

    /**
     * 配置变更时的回调方法
     * @param value 新的配置值
     */
    void onChange(String value);

}