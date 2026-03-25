package com.srwasu.framework.operatelog.core.annotations;

import java.lang.annotation.*;

/**
 * @author yxs
 * @description 标记该注解的方法将不会记录操作日志
 * @create 2025/7/4 21:33
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NoOperateLog {
}
