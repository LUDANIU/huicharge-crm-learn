package com.huicharge.huichargecrm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 鲁昊天
 * @date 2024/12/11
 */
@RestController
public class TestController {
    @GetMapping
    public String test() {
        return "hello world";
    }
}
