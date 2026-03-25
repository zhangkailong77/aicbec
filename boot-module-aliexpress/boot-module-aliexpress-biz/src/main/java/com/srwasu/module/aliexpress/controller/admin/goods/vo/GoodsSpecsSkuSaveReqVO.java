package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通-商品规格-最小存货单位新增/修改 Request VO")
@Data
public class GoodsSpecsSkuSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2827")
    private Long id;

    @Schema(description = "规格详情")
    private String content;

    @Schema(description = "库存")
    private Integer stock;

    @Schema(description = "原价", example = "25752")
    private BigDecimal originalPrice;

    @Schema(description = "现价", example = "18823")
    private BigDecimal currentPrice;

    @Schema(description = "商品规格主键", example = "20906")
    private Long specsId;

    @Schema(description = "商品主键", example = "21441")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

}