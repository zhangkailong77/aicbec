package com.srwasu.module.ozon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * @author: lambyang
 * @date: 2025/01/19 20:29:17
 * @version: 1.0
 */
@Getter
@AllArgsConstructor
public enum ProductStatusEnum {
    SYS_ZS(0, "在售"),
    SYS_TS(1, "停售");

    /**
     * 状态
     */
    private final Integer status;
    /**
     * 资源类型名
     */
    private final String name;

    public static String getNameFromCode(int code){
        ProductStatusEnum productStatusEnum= Arrays.stream(ProductStatusEnum.values()).filter(d->d.status==code).findFirst().orElseThrow(() -> new IllegalArgumentException("没有找到code: " + code));
        return productStatusEnum.getName();
    }
}
