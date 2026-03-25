package com.srwasu.module.amazon.controller.admin.attributes.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 商品自定义属性 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AttributesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9008")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "商品id", example = "16224")
    @ExcelProperty("商品id")
    private Integer spuId;

    @Schema(description = "属性名")
    @ExcelProperty("属性名")
    private String attribute;

    @Schema(description = "属性值")
    @ExcelProperty("属性值")
    private String attributeValue;

    @Schema(description = "是否定制，0默认品牌，1定制属性")
    @ExcelProperty("是否定制，0默认品牌，1定制属性")
    private Integer isCustom;

}
