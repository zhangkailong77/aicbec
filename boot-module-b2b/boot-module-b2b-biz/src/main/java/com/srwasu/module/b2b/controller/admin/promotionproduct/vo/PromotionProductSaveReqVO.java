package com.srwasu.module.b2b.controller.admin.promotionproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - b2b-外贸直通车-产品新增/修改 Request VO")
@Data
public class PromotionProductSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20884")
    private Long id;

    @Schema(description = "外贸直通车id", example = "20102")
    private Long promotionId;

    @Schema(description = "产品id", example = "13274")
    private Long productId;

    @Schema(description = "状态", example = "13274")
    private Long status;

}