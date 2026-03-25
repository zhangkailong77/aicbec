package com.srwasu.module.amazon.controller.admin.spuimages.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 商品图片新增/修改 Request VO")
@Data
public class SpuImagesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23229")
    private Integer id;

    @Schema(description = "库存商品id", example = "1374")
    private Integer spuId;

    @Schema(description = "图片名字", example = "王五")
    private String name;

    @Schema(description = "图床地址", example = "https://www.iocoder.cn")
    private String imgUrl;

}
