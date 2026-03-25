package com.srwasu.module.aliexpress.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通-我的购物车新增/修改 Request VO")
@Data
public class CartSaveReqVO {

    @Schema(description = "id主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28945")
    private Long id;

    @Schema(description = "商品主键", example = "26915")
    private Long goodsId;

    @Schema(description = "商品销售价", example = "4623")
    private BigDecimal retailPrice;

    @Schema(description = "商品运费", example = "16087")
    private BigDecimal freightPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

}