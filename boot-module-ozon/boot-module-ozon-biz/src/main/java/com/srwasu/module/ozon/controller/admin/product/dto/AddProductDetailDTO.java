package com.srwasu.module.ozon.controller.admin.product.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.math.BigDecimal;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-05
 * @Description: 商品详情
 * @Version: 1.0
 */
@Schema(description = "ozon - 商品详情添加 Request DTO")
@Data
public class AddProductDetailDTO {

    @Schema(description = "货号",required = true)
    private String code;

    @Schema(description = "条形码",required = true)
    private String barCode;

    @Schema(description = "原价",required = true)
    @Min(0)
    @Max(99999)
    private BigDecimal originalPrice;

    @Schema(description = "price",required = true)
    @Min(0)
    @Max(99999)
    private BigDecimal price;

    @Schema(description = "库存数量")
    private Integer num;

    @Schema(description = "体积")
    private String volume;

    @Schema(description = "包装前体积")
    private String frontVolume;

    @Schema(description = "重量")
    private String weight;

    @Schema(description = "包装前重量")
    private String frontWeight;

    @Schema(description = "变体特征(JSON格式)")
    private String feature;

    @Schema(description = "商品图片地址,多个用逗号(,)分隔")
    private String imgUrl;

    @Schema(description = "商品视频地址,多个用逗号(,)分隔")
    private String videoUrl;

    @Schema(description = "商品视频封面地址")
    private String videoImgUrl;

    @Schema(description = "3x4商品图片地址")
    private String imgxUrl;

    @Schema(description = "颜色样本")
    private String colorSample;

    @Schema(description = "参赛组ID",required = true)
    private Long storeId;

    @Schema(description = "比赛ID",required = true)
    private Long matchId;
}
