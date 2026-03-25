package com.srwasu.module.ozon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: lambyang
 * @date: 2025/01/19 20:29:17
 * @version: 1.0
 */
@Getter
@AllArgsConstructor
public enum SystemStatusEnum {
    SYS_ZC(0, "正常"),
    SYS_TY(1, "停用");

    /**
     * 状态
     */
    private final Integer status;
    /**
     * 资源类型名
     */
    private final String name;
}
