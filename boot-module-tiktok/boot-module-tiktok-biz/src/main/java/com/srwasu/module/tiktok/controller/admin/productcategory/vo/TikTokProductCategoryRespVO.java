package com.srwasu.module.tiktok.controller.admin.productcategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 商品分类 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductCategoryRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32272")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("分类名称")
    private String categoryName;

    @Schema(description = "创建人姓名;创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("创建人姓名;创建人姓名")
    private String createName;

    @Schema(description = "创建时间;创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间;创建时间")
    private LocalDateTime createTime;

}