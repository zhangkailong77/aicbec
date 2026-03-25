package com.srwasu.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 项目的启动类
 * @author BOOT源码
 */
@SuppressWarnings("SpringComponentScan") // 忽略 IDEA 无法识别 ${boot.info.base-package}
@SpringBootApplication(scanBasePackages = {"com.srwasu.module.ozon", "${boot.info.base-package}.module"})
@EnableAsync
public class  BootServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootServerApplication.class, args);
    }

}
