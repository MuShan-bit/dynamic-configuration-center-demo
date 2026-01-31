package com.example.redisson.controller;

import com.example.dcc.api.ConfigCenter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 配置管理控制器
 * @author mushan
 */
@RestController
@RequestMapping("/config")
public class ConfigController {

    private final ConfigCenter configCenter;

    public ConfigController(ConfigCenter configCenter) {
        this.configCenter = configCenter;
    }

    /**
     * 获取配置值
     */
    @GetMapping("/{key}")
    public String getConfig(@PathVariable String key) {
        return configCenter.get(key);
    }

    /**
     * 更新配置值
     */
    @PostMapping("/{key}")
    public String updateConfig(@PathVariable String key, @RequestBody String value) {
        configCenter.update(key, value);
        return "Config updated successfully: " + key + " = " + value;
    }
}