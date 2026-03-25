package com.srwasu.module.amazon.controller.admin.goodsadvertises.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "亚马逊管理后台 - 广告_商品关联新增/修改 Request VO")
@Data
public class GoodsAdvertisesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3046")
    private Integer id;

    @Schema(description = "商品名称")
    private String goodsTitle;

    @Schema(description = "商品价格", example = "11494")
    private BigDecimal goodsPrice;

    @Schema(description = "商品图片地址")
    private String goodsImg;

    @Schema(description = "库存")
    private Integer goodsStock;

    @Schema(description = "广告id", example = "27184")
    private Integer refAdvertiseId;

}
