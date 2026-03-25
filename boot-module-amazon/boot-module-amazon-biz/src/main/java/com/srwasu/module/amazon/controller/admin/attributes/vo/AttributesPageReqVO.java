package com.srwasu.module.amazon.controller.admin.attributes.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "亚马逊管理后台 - 商品自定义属性分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AttributesPageReqVO extends PageParam {

    @Schema(description = "商品id", example = "16224")
    private Integer spuId;

    @Schema(description = "属性名")
    private String attribute;

    @Schema(description = "属性值")
    private String attributeValue;

    @Schema(description = "是否定制，0默认品牌，1定制属性")
    private Integer isCustom;

}
