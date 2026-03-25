package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-商品规格新增/修改 Request VO")
@Data
public class GoodsSpecsSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26829")
    private Long id;

    @Schema(description = "规格序号")
    private Integer specCode;

    @Schema(description = "规格名称", example = "王五")
    private String specName;

    @Schema(description = "规格详情（逗号分割）")
    private String specValue;

    @Schema(description = "商品主键", example = "30384")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

}