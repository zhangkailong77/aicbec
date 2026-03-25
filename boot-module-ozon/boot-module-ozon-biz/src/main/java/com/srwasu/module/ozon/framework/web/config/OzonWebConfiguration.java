package com.srwasu.module.ozon.framework.web.config;

import com.srwasu.framework.swagger.config.BootSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ozon 模块的 web 组件的 Configuration
 *
 * @author BOOT源码
 */
@Configuration(proxyBeanMethods = false)
public class OzonWebConfiguration {

    /**
     * system 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi ozonGroupedOpenApi() {
        return BootSwaggerAutoConfiguration.buildGroupedOpenApi("ozon");
    }

}
