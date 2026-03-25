package com.srwasu.framework.file.config;

import com.srwasu.framework.file.core.client.FileClientFactory;
import com.srwasu.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * 文件配置类
 *
 * @author BOOT源码
 */
@AutoConfiguration
public class BootFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
