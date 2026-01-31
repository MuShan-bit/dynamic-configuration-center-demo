package com.example.redisson.vo;

import com.example.dcc.annotations.DynamicConfig;
import org.springframework.stereotype.Component;

/**
 * 测试动态配置的 Bean
 * @author mushan
 */
@Component
public class TestDcc {

    @DynamicConfig(key = "name", defaultValue = "mushan")
    private String name;

    @DynamicConfig(key = "age", defaultValue = "18")
    private Integer age;

    @DynamicConfig(key = "enabled", defaultValue = "true")
    private Boolean enabled;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String toString() {
        return "TestDcc{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", enabled=" + enabled +
                '}';
    }
}