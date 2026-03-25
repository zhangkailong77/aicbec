package com.srwasu.module.ozon.controller.admin.brand.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-06
 * @Description:
 * @Version: 1.0
 */
@Data
public class ProductBrandVO {

    private Long id;

    private String name;

    private Long categoryId;

    private Date createTime;

    private String logoUrl;

    private String productUrl;

    private String remark;

    private String status;
}
