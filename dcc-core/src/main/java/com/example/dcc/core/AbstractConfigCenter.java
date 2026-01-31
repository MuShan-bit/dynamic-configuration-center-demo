package com.example.dcc.core;

import com.example.dcc.api.ConfigCenter;
import com.example.dcc.api.ConfigListener;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 配置中心抽象基类，提供监听器管理功能
 * @author mushan
 */
public abstract class AbstractConfigCenter implements ConfigCenter {

    protected final Map<String, List<ConfigListener>> listeners = new ConcurrentHashMap<>();

    @Override
    public void addListener(String key, ConfigListener listener) {
        listeners.computeIfAbsent(key, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    /**
     * 通知监听器配置变更
     * @param key 配置键
     * @param value 新的配置值
     */
    protected void notifyListeners(String key, String value) {
        List<ConfigListener> keyListeners = listeners.get(key);
        if (keyListeners != null) {
            for (ConfigListener listener : keyListeners) {
                try {
                    listener.onChange(value);
                } catch (Exception e) {
                    System.err.println("Error notifying listener for key: " + key);
                    e.printStackTrace();
                }
            }
        }
    }

}