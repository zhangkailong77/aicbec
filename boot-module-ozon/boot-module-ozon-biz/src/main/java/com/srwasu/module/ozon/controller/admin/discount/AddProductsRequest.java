package com.srwasu.module.ozon.controller.admin.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/8 23:52
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/8 23:52
 * @Descripttion:接收包含productIds字段的对象
 */

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class AddProductsRequest {
    // Getter and Setter
    private List<Long> productIds;

}
