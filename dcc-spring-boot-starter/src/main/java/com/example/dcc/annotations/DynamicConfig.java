package com.example.dcc.annotations;

import java.lang.annotation.*;

/**
 * 动态配置注解
 * @author mushan
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DynamicConfig {

    /**
     * 配置键
     * @return 配置键
     */
    String key();

    /**
     * 默认值
     * @return 默认值
     */
    String defaultValue() default "";

}