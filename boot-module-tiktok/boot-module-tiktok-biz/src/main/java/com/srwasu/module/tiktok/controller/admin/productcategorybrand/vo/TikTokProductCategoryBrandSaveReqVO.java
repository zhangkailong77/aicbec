package com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 商品分类品牌新增/修改 Request VO")
@Data
public class TikTokProductCategoryBrandSaveReqVO {

    @Schema(description = "主键", example = "25914")
    private Long id;

    @Schema(description = "分类ID", example = "11877")
    private String categoryId;

    @Schema(description = "品牌名称", example = "芋艿")
    private String brandName;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "创建人姓名不能为空")
    private String createName;

}