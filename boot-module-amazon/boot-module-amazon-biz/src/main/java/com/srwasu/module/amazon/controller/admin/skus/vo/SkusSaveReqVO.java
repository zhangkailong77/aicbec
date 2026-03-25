package com.srwasu.module.amazon.controller.admin.skus.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;

import java.util.*;
import java.math.BigDecimal;

@Schema(description = "亚马逊管理后台 - 商品规格新增/修改 Request VO")
@Data
public class SkusSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4891")
    private Integer id;

    @Schema(description = "库存id", example = "19939")
    private Integer goodsId;

    @Schema(description = "规格,使用,隔开")
    private String skuContent;

    @Schema(description = "规格值,使用,隔开")
    private String skuValue;

    @Schema(description = "库存容量")
    private Integer stock;

    @Schema(description = "价格", example = "8971")
    private BigDecimal price;

}
