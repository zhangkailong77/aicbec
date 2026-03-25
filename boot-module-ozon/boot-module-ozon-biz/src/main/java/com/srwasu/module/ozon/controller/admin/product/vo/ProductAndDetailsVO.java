package com.srwasu.module.ozon.controller.admin.product.vo;


import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Data
public class ProductAndDetailsVO {

    private Long id;

    private String img;

    private String sku;

    private Integer detailNum;

    private String status;

    private String name;

    private String category;

    private BigDecimal originalPrice;

    private BigDecimal price;

    private Integer num;

    private String barCode;

    private Integer eval;

    private Integer rating;

    private Integer contentRating;
    
    private Date createTime;

    private List<ProductDetailDO> details;
}
