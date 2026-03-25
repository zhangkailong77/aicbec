package com.srwasu.module.ozon.controller.admin.stock.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/09
 **/
@Schema(description = "Ozon管理后台 - Ozon库存商品")
@Data
public class StockProductVO {
    @Schema(description = "库存ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12345")
    private Long id;
    @Schema(description = "仓库ID", example = "1")
    private Long warehouseId;
    @Schema(description = "商品详情Id")
    private Long productDetailId;
    @Schema(description = "商品Id")
    private Long productId;
    private String photo;
    private String catalogNumber;
    private String name;
    private BigDecimal originalPrice;
    private BigDecimal sellingPrice;
    private Integer quantity;
    private Integer totalQuantity;
    private Date createTime;
}
