package com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 商品分类品牌 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductCategoryBrandRespVO {

    @Schema(description = "主键", example = "25914")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "分类ID", example = "11877")
    @ExcelProperty("分类ID")
    private Long categoryId;

    @Schema(description = "品牌名称", example = "芋艿")
    @ExcelProperty("品牌名称")
    private String brandName;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}