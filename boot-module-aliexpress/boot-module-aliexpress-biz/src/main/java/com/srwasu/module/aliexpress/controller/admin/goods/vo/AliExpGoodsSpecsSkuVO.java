package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author huanx
 * @date 2024/1/16 11:02
 */
@Data
public class AliExpGoodsSpecsSkuVO {
    @Schema(description = "主键id,存在时更新，不存在时新增", example = "123")
    private Long id;
    @Schema(description = "商品规格主键", example = "123")
    private Long specsId;

    @Schema(description = "规格详情",example = "35,x")
    private String content;

    @Schema(description = "库存",example = "999")
    private Integer stock;

    @Schema(description = "原价", example = "600")
    private BigDecimal originalPrice;

    @Schema(description = "现价", example = "580")
    private BigDecimal currentPrice;

    @Schema(description = "删除符,默认false", example = "false")
    private Boolean deleted = false;


}
