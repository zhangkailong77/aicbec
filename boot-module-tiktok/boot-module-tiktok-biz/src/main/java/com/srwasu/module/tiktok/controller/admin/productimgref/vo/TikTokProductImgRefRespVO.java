package com.srwasu.module.tiktok.controller.admin.productimgref.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - TikTok-商品图片关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductImgRefRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20054")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "商品id", example = "26754")
    @ExcelProperty("商品id")
    private Long productId;

    @Schema(description = "文件id", example = "15562")
    @ExcelProperty("文件id")
    private Long fileId;

    @Schema(description = "文件url", example = "15562")
    @ExcelProperty("文件url")
    private String fileUrl;

    @Schema(description = "是否代表图（0否 1是）")
    @ExcelProperty("是否代表图（0否 1是）")
    private Boolean isMain;

    @Schema(description = "创建人姓名", example = "张三")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}