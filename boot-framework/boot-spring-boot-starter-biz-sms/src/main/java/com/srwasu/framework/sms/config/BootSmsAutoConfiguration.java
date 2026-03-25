package com.srwasu.framework.sms.config;

import com.srwasu.framework.sms.core.client.SmsClientFactory;
import com.srwasu.framework.sms.core.client.impl.SmsClientFactoryImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * 短信配置类
 *
 * @author BOOT源码
 */
@AutoConfiguration
public class BootSmsAutoConfiguration {

    @Bean
    public SmsClientFactory smsClientFactory() {
        return new SmsClientFactoryImpl();
    }

}
