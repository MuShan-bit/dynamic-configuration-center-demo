package com.example.dcc;

import com.example.dcc.annotations.DynamicConfig;
import com.example.dcc.api.ConfigCenter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;

import java.lang.reflect.Field;

/**
 * 动态配置 Bean 后置处理器
 * @author mushan
 */
public class DynamicConfigBeanPostProcessor implements BeanPostProcessor {

    private static final Logger log = LoggerFactory.getLogger(DynamicConfigBeanPostProcessor.class);

    private final ConfigCenter configCenter;

    @Autowired
    public DynamicConfigBeanPostProcessor(ConfigCenter configCenter) {
        this.configCenter = configCenter;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        Class<?> clazz = bean.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            DynamicConfig dc = field.getAnnotation(DynamicConfig.class);
            if (dc == null) {
                continue;
            }

            field.setAccessible(true);

            String key = dc.key();
            String value = configCenter.get(key);

            if (value == null || value.isEmpty()) {
                value = dc.defaultValue();
            }

            Object converted = convert(value, field.getType());

            try {
                field.set(bean, converted);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException(e);
            }

            registerListener(bean, field, key);
        }

        return bean;
    }

    private void registerListener(Object bean, Field field, String key) {
        configCenter.addListener(key, newValue -> {
            try {
                Object converted = convert(newValue, field.getType());
                field.set(bean, converted);
            } catch (Exception e) {
                log.error("注册监听失败", e);
            }
        });
    }

    private Object convert(String value, Class<?> type) {
        if (type == int.class || type == Integer.class) {
            return Integer.parseInt(value);
        }
        if (type == long.class || type == Long.class) {
            return Long.parseLong(value);
        }
        if (type == boolean.class || type == Boolean.class) {
            return Boolean.parseBoolean(value);
        }
        return value;
    }
}