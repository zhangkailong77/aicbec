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
public enum BrandStatusEnum {
    SYS_TG(0, "通过"),
    SYS_JJ(1, "拒绝");

    /**
     * 状态
     */
    private final Integer status;
    /**
     * 资源类型名
     */
    private final String name;

    public static String getNameFromCode(int code){
        BrandStatusEnum productStatusEnum= Arrays.stream(BrandStatusEnum.values()).filter(d->d.status==code).findFirst().orElseThrow(() -> new IllegalArgumentException("没有找到code: " + code));
        return productStatusEnum.getName();
    }
}
