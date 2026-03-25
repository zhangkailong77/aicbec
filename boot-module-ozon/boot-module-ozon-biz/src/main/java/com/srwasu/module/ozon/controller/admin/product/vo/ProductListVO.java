package com.srwasu.module.ozon.controller.admin.product.vo;


import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-05
 * @Description: 商品列表(简略)
 * @Version: 1.0
 */
@Data
public class ProductListVO {

    private Long id;

    private String img;

    private String sku;

    private String code;

    private String name;

    private String category;

    private BigDecimal originalPrice;

    private BigDecimal price;

    private Integer num;
}
