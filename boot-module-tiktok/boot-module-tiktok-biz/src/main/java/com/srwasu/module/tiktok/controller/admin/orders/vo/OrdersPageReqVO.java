package com.srwasu.module.tiktok.controller.admin.orders.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - tiktok订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrdersPageReqVO extends PageParam {

    @Schema(description = "产品id", example = "21790")
    private Integer productId;

    @Schema(description = "买方")
    private String owner;

    @Schema(description = "状态 0未支付 1等待发货 2在途中 3待领取 4已送达 5已完成", example = "0")
    private String status;

    @Schema(description = "卖家id", example = "2")
    private Integer sellerId;
    @Schema(description = "邮寄方式")
    private String shippingMethod;

    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "申请原因", example = "不好")
    private String reason;

    @Schema(description = "退款金额")
    private String refundAmount;

    @Schema(description = "赔偿金额")
    private String compensationAmount;

    @Schema(description = "取消请求处理 0申请中 1接受 2拒绝")
    private Integer cancelFlag;

    @Schema(description = "退货状态 0退货/退款申请中 1退货成功 2拒绝退货退款 3存在争议")
    private Integer returnFlag;
    @Schema(description = "打印标签状态，0未打印，1已打印")
    private Integer printFlag;

}