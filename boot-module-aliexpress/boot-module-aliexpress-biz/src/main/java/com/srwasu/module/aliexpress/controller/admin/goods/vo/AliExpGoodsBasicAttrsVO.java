package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author huanx
 * @date 2024/1/16 10:33
 */
@Data
public class AliExpGoodsBasicAttrsVO {

    @Schema(description = "主键id")
    private Long id;

    @Schema(description = "属性", example = "颜色")
    private String attribute;

    @Schema(description = "属性值", example = "红色")
    private String attributeValue;

    @Schema(description = "删除符,默认false", example = "false")
    private Boolean deleted = false;
}
