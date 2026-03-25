package com.srwasu.framework.operatelog.config;

import com.srwasu.framework.operatelog.core.aop.OperateLogAspect;
import com.srwasu.framework.operatelog.core.service.OperateLogFrameworkService;
import com.srwasu.framework.operatelog.core.service.OperateLogFrameworkServiceImpl;
import com.srwasu.module.system.api.logger.OperateLogApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class BootOperateLogAutoConfiguration {

    @Bean
    public OperateLogAspect operateLogAspect() {
        return new OperateLogAspect();
    }

    @Bean
    public OperateLogFrameworkService operateLogFrameworkService(OperateLogApi operateLogApi) {
        return new OperateLogFrameworkServiceImpl(operateLogApi);
    }

}
