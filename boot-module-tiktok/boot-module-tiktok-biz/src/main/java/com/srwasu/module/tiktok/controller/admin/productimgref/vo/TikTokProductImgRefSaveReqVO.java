package com.srwasu.module.tiktok.controller.admin.productimgref.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Schema(description = "管理后台 - TikTok-商品图片关联新增/修改 Request VO")
@Data
public class TikTokProductImgRefSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20054")
    private Long id;

    @Schema(description = "商品id", example = "26754")
    private Long productId;

    @Schema(description = "文件id", example = "15562")
    private Long fileId;

    @Schema(description = "是否代表图（0否 1是）")
    private Boolean isMain;

    @Schema(description = "创建人姓名", example = "张三")
    private String createName;

}