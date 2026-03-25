package com.srwasu.module.tiktok.controller.admin.productspecdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 商品规格详情 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductSpecDetailRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2569")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "规格ID", example = "1275")
    @ExcelProperty("规格ID")
    private Integer specId;

    @Schema(description = "选项名称", example = "王五")
    @ExcelProperty("选项名称")
    private String optionName;

    @Schema(description = "选项图片")
    @ExcelProperty("选项图片")
    private String optionImage;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}