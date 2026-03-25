package com.srwasu.module.lazada.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - lazada-订单新增/修改 Request VO")
@Data
public class OrderSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12161")
    private Long id;

    @Schema(description = "s_id", example = "19139")
    private Long sId;

    @Schema(description = "订单名称")
    private String title;

    @Schema(description = "购买人")
    private String owner;

    @Schema(description = "金额", example = "9367")
    private BigDecimal price;

    @Schema(description = "银行")
    private String bank;

    @Schema(description = "状态 0处理中 1已发货  -3有争议 -2接受退货 -4 待发货 -5 退款申请中 ", example = "2")
    private String status;

    @Schema(description = "中文状态")
    private String statusChinese;

    @Schema(description = "所有渠道")
    private String chanel;

    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "打印出货单状态")
    private String printFlag;

    @Schema(description = "申请原因", example = "不好")
    private String reason;

    @Schema(description = "退款金额")
    private String refundAmount;

    @Schema(description = "赔偿金额")
    private String compensationAmount;

    @Schema(description = "申请解决方案", example = "2")
    private String refundType;

    @Schema(description = "0争议1:接受")
    private Integer flag;

    @Schema(description = "正向物流")
    private String logistics;

    @Schema(description = "商品图片")
    private String productImg;

    @Schema(description = "规格")
    private String specifications;


    private Integer num;

    private BigDecimal totalPrice;

    private String orderUser;

}