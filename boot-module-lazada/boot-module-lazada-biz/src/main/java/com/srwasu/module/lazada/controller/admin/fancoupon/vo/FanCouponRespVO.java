package com.srwasu.module.lazada.controller.admin.fancoupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "店铺粉丝券响应 VO")
public class FanCouponRespVO {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "店铺ID")
    private Long sId;

    @Schema(description = "优惠券名称")
    private String name;

    @Schema(description = "使用开始时间")
    private LocalDateTime useBeginTime;

    @Schema(description = "使用结束时间")
    private LocalDateTime useEndTime;

    @Schema(description = "适用范围")
    private Integer apply;

    @Schema(description = "最低消费金额")
    private Double limitMin;

    @Schema(description = "最高优惠金额")
    private Double limitMax;

    @Schema(description = "单笔订单优惠上限")
    private Double maxDiscount;

    @Schema(description = "可使用数量")
    private Integer count;

    @Schema(description = "每个买家的最大配额")
    private Integer quota;

    @Schema(description = "提前标记")
    private String earlyFlag;

    @Schema(description = "提前时间")
    private LocalDateTime earlyTime;

    @Schema(description = "状态")
    private Integer status;
}
