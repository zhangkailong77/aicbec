package com.srwasu.module.tiktok.controller.admin.productspecdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 商品规格详情新增/修改 Request VO")
@Data
public class TikTokProductSpecDetailSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2569")
    private Integer id;

    @Schema(description = "规格ID", example = "1275")
    private Integer specId;

    @Schema(description = "选项名称", example = "王五")
    private String optionName;

    @Schema(description = "选项图片")
    private String optionImage;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "创建人姓名不能为空")
    private String createName;

}