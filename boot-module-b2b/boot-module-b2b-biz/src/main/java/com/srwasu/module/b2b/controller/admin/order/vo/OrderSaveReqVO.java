package com.srwasu.module.b2b.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - b2b-交易订单新增/修改 Request VO")
@Data
public class OrderSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12535")
    private Long id;

    @Schema(description = "卖家id")
    private Long sellInfo;

    @Schema(description = "产品信息", example = "25047")
    private Long productId;

    @Schema(description = "订单金额")
    private Double orderMoney;

    @Schema(description = "出口/运输")
    private Integer transFlag;

    @Schema(description = "状态", example = "1")
    private Integer status;

    private String sellName;

}