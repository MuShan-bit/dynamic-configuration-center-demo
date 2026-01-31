package com.example.redisson;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot + Redisson 配置中心示例
 * @author mushan
 */
@SpringBootApplication
public class RedissonExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedissonExampleApplication.class, args);
        System.out.println("=== Spring Boot + Redisson 配置中心示例启动成功 ===");
        System.out.println("访问 http://localhost:8080/dcc/test/hello 查看动态配置");
        System.out.println("访问 http://localhost:8080/config/{key} 获取配置");
        System.out.println("POST http://localhost:8080/config/{key} 更新配置");
    }

}