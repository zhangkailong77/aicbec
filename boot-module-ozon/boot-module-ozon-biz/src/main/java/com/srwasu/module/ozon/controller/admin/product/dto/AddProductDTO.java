package com.srwasu.module.ozon.controller.admin.product.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-05
 * @Description: 添加商品
 * @Version: 1.0
 */
@Schema(description = "ozon - 商品添加 Request DTO")
@Data
public class AddProductDTO {

    @Schema(description = "商品名称",required = true)
    private String name;

    @Schema(description = "商品描述")
    private String description;

    @Schema(description = "商品分类ID",required = true)
    private Long categoryId;

    @Schema(description = "商品品牌ID")
    private Long brandId;

    @Schema(description = "商品证书ID")
    private Long certificateId;

    @Schema(description = "商品是否公开（0-Y 1-N）",required = true)
    private Integer visibility;

    @Schema(description = "商品简介")
    private String info;

    @Schema(description = "原产地")
    private String origin;

    @Schema(description = "商品属性")
    private String property;

    @Schema(description = "参赛组ID",required = true)
    private Long storeId;

    @Schema(description = "比赛ID",required = true)
    private Long matchId;

    @Schema(description = "商品详情列表(多个变体)")
    private List<AddProductDetailDTO> details;
}
