package com.srwasu.module.amazon.controller.admin.attributes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 商品自定义属性新增/修改 Request VO")
@Data
public class AttributesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9008")
    private Integer id;

    @Schema(description = "商品id", example = "16224")
    private Integer spuId;

    @Schema(description = "属性名")
    private String attribute;

    @Schema(description = "属性值")
    private String attributeValue;

    @Schema(description = "是否定制，0默认品牌，1定制属性")
    private Integer isCustom;

}
