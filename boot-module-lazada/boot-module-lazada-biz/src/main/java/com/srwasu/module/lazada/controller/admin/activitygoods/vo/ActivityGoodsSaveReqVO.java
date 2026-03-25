package com.srwasu.module.lazada.controller.admin.activitygoods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - lazada促销关联商品新增/修改 Request VO")
@Data
public class ActivityGoodsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13730")
    private Long id;

    @Schema(description = "折扣活动id", example = "5076")
    private Long activityId;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "商品名称", example = "王五")
    private String goodName;

    @Schema(description = "原价", example = "17180")
    private String actualPrice;

    @Schema(description = "售价", example = "235")
    private String price;

    @Schema(description = "折扣")
    private String rate;

    @Schema(description = "库存")
    private String amount;

    @Schema(description = "促销库存")
    private String promotionAmount;

    @Schema(description = "0开启/1关闭")
    private Integer flag;

    @Schema(description = "购买限制flag0无限制1设定限制")
    private Integer buyFlag;

    @Schema(description = "购买限定值")
    private Integer buyLimit;

    @Schema(description = "规格")
    private String specifications;

    @Schema(description = "折扣金额")
    private String rateMoney;

    @Schema(description = "图片")
    private String img;

    @Schema(description = "出货天数")
    private String shippingDays;

    @Schema(description = "主要商品id")
    private String mainProduct;

    @Schema(description = "商品id", example = "10575")
    private String productId;

}