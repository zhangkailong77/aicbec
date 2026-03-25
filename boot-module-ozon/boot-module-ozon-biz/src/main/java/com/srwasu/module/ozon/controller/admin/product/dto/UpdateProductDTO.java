package com.srwasu.module.ozon.controller.admin.product.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-05
 * @Description: 添加商品
 * @Version: 1.0
 */
@Schema(description = "ozon - 商品修改 Request DTO")
@Data
public class UpdateProductDTO {

    @Schema(description = "商品ID",required = true)
    private Long id;

    @Schema(description = "商品分类ID",required = true)
    private Long categoryId;

    @Schema(description = "商品名",required = true)
    private String name;

    @Schema(description = "商品品牌ID")
    private Long brandId;

    @Schema(description = "商品证书ID")
    private Long certificateId;

    @Schema(description = "商品简介")
    private String info;

    @Schema(description = "原产地")
    private String origin;

    @Schema(description = "属性")
    private String property;

    @Schema(description = "商品详情ID",required = true)
    private Long detailId;

    @Schema(description = "原价",required = true)
    private BigDecimal originalPrice;

    @Schema(description = "价格",required = true)
    private BigDecimal price;

    @Schema(description = "库存",required = true)
    private Integer num;

    @Schema(description = "尺寸")
    private String volume;

    @Schema(description = "包装前尺寸")
    private String frontVolume;

    @Schema(description = "重量")
    private String weight;

    @Schema(description = "包装前重量")
    private String frontWeight;

    @Schema(description = "特征与变体")
    private String feature;

    @Schema(description = "图片路径（多张,隔开）")
    private String imgUrl;

    @Schema(description = "视频路径")
    private String videoUrl;

    @Schema(description = "商品视频封面地址")
    private String videoImgUrl;

    @Schema(description = "3x4商品图片地址")
    private String imgxUrl;

    @Schema(description = "商品货号",required = true)
    private String code;

    @Schema(description = "条形码",required = true)
    private String barCode;

    @Schema(description = "颜色样板",required = true)
    private String colorSample;
}
