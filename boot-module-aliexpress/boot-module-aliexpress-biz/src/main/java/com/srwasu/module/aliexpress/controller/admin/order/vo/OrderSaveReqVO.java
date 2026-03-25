package com.srwasu.module.aliexpress.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通-订单新增/修改 Request VO")
@Data
public class OrderSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4473")
    private Long id;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "数量")
    private Integer num;

    @Schema(description = "卖家主键", example = "23857")
    private Long sellerId;

    @Schema(description = "总金额", example = "3481")
    private BigDecimal amountPrice;

    @Schema(description = "订单状态 订单状态：0 待付款 1 待发货 2 待收货 3 已完成" , example = "1")
    private Integer status;

    @Schema(description = "邮费", example = "22159")
    private BigDecimal freightPrice;

    @Schema(description = "折扣活动减免", example = "1786")
    private BigDecimal discountedPrice;

    @Schema(description = "实付价", example = "29207")
    private BigDecimal actualPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

}