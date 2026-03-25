package com.srwasu.module.ozon.controller.admin.product.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Data
public class ProductVO  {

    private Long id;

    private Long categoryId;

    private String category;

    private String name;

    private Integer eval;

    private Integer rating;

    private Integer contentRating;

    private Long brandId;

    private String brand;

    private Long certificateId;

    private String certificate;

    private String description;

    private String info;

    private String origin;

    private String property;

    private Long detailId;

    private BigDecimal originalPrice;

    private BigDecimal price;

    private Integer num;

    private String volume;

    private String frontVolume;

    private String weight;

    private String frontWeight;

    private String feature;

    private String imgUrl;

    private String videoUrl;

    private String videoImgUrl;

    private String imgxUrl;

    private String sku;

    private String code;

    private String barCode;

    private String colorSample;

    private String status;

    private Date createTime;

    private Date updateTime;
}
