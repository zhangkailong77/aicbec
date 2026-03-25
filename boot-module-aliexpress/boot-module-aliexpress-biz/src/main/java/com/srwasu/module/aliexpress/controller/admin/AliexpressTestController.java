package com.srwasu.module.aliexpress.controller.admin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.PermitAll;

/**
 * @author pano
 * @date 2024/1/4
 **/
@RestController
@RequestMapping("/aliexpress/test")
public class AliexpressTestController {

    /**
     * 测试
     */
    @PermitAll
    @GetMapping("/test")
    public String test() {
        return "test";
    }
}
