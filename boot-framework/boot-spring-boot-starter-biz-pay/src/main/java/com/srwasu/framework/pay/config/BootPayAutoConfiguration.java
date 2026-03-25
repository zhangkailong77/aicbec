package com.srwasu.framework.pay.config;

import com.srwasu.framework.pay.core.client.PayClientFactory;
import com.srwasu.framework.pay.core.client.impl.PayClientFactoryImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * 支付配置类
 *
 * @author BOOT源码
 */
@AutoConfiguration
public class BootPayAutoConfiguration {

    @Bean
    public PayClientFactory payClientFactory() {
        return new PayClientFactoryImpl();
    }

}
