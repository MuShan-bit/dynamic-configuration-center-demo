package com.example.redisson.controller;

import com.example.redisson.vo.TestDcc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试动态配置的控制器
 * @author mushan
 */
@RestController
@RequestMapping("/dcc/test")
public class TestDccController {

    private final TestDcc testDcc;

    public TestDccController(TestDcc testDcc) {
        this.testDcc = testDcc;
    }

    @GetMapping("/hello")
    public String test() {
        return testDcc.toString();
    }
}