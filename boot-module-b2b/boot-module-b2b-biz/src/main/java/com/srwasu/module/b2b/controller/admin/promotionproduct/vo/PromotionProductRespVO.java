package com.srwasu.module.b2b.controller.admin.promotionproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-外贸直通车-产品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PromotionProductRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20884")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "外贸直通车id", example = "20102")
    @ExcelProperty("外贸直通车id")
    private Long promotionId;

    @Schema(description = "产品id", example = "13274")
    @ExcelProperty("产品id")
    private Long productId;

}