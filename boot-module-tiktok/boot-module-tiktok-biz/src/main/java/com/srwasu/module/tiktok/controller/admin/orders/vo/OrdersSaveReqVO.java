package com.srwasu.module.tiktok.controller.admin.orders.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - tiktok订单新增/修改 Request VO")
@Data
public class OrdersSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7946")
    private Long id;

    @Schema(description = "产品id", example = "21790")
    private Integer productId;

    @Schema(description = "买方")
    private String owner;

    @Schema(description = "状态 0未支付 1等待发货 2在途中 3待领取 4已送达 5已完成", example = "1")
    private Integer status;
    @Schema(description = "邮寄方式")
    private String shippingMethod;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "申请原因", example = "不好")
    private String reason;

    @Schema(description = "退款金额")
    private String refundAmount;

    @Schema(description = "赔偿金额")
    private String compensationAmount;

    @Schema(description = "取消请求处理 0申请中 1接受 2拒绝")
    private Integer cancelFlag;
    @Schema(description = "打印标签状态，0未打印，1已打印")
    private Integer printFlag;
    @Schema(description = "退货状态 0退货/退款申请中 1退货成功 2拒绝退货退款 3存在争议")
    private Integer returnFlag;

}