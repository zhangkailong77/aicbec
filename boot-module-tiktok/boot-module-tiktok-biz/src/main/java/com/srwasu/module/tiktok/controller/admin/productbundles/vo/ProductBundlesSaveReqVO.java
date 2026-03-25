package com.srwasu.module.tiktok.controller.admin.productbundles.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - tiktok产品捆绑包新增/修改 Request VO")
@Data
public class ProductBundlesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28551")
    private Long id;

    @Schema(description = "捆绑包名称")
    private String title;

    @Schema(description = "产品ids")
    private String productIds;

    @Schema(description = "使用状态 0是未启用 1启用", example = "1")
    private Integer status;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
}