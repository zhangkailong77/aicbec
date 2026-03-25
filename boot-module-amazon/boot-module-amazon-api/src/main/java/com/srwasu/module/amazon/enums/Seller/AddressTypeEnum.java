package com.srwasu.module.amazon.enums.Seller;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 地址类型枚举
 *
 * @author HUIHUI
 */
@Getter
@AllArgsConstructor
public enum AddressTypeEnum {

    //地址类型，0亚马逊/办公地址/网店地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址

    /**
     * 亚马逊地址
     */
    YMX_ADDRESS(0),

    /**
     * 1亚马逊账单地址
     */
    YMXBILL_ADDRESS(1),

    /**
     * 2正式注册公司地址
     */
    YMXREGISTE_ADDRESS(2),

    /**
     * 3退货地址
     */
    YMXRETURN_ADDRESS(3),

    /**
     * 4发货地址
     */
    YMXSEND_ADDRESS(4);

    private final Integer type;

}
