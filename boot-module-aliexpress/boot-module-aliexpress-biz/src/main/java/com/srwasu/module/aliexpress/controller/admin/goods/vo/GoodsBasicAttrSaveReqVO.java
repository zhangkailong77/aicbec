package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-商品基本属性新增/修改 Request VO")
@Data
public class GoodsBasicAttrSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20148")
    private Long id;

    @Schema(description = "属性")
    private String attribute;

    @Schema(description = "属性值")
    private String attributeValue;

    @Schema(description = "商品主键", example = "30212")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "张三")
    private String createName;

}