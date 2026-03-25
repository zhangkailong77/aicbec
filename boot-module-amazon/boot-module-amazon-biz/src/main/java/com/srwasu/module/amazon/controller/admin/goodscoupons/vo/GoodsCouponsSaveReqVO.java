package com.srwasu.module.amazon.controller.admin.goodscoupons.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "亚马逊管理后台 - 优惠券_商品关联新增/修改 Request VO")
@Data
public class GoodsCouponsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24517")
    private Integer id;

    @Schema(description = "商品名称")
    private String goodsTitle;

    @Schema(description = "商品价格", example = "11160")
    private BigDecimal goodsPrice;

    @Schema(description = "商品图片地址")
    private String goodsImg;

    @Schema(description = "库存")
    private Integer goodsStock;

    @Schema(description = "优惠券id", example = "21515")
    private Integer refCouponId;

}
