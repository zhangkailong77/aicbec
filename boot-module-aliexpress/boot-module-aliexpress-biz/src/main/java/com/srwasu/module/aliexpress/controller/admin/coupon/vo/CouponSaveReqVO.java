package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 速卖通-店铺优惠券新增/修改 Request VO")
@Data
public class CouponSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21899")
    private Long id;
    @Schema(description = "团队id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21899")
    private Long teamId;

    @Schema(description = "活动名称", example = "李四")
    private String name;

    @Schema(description = "优惠券活动类型  1 领取型优惠券活动 2 定向发放型优惠券活动 3 秒抢优惠券活动 4 聚人气优惠券活动", example = "2")
    private Integer type;

    @Schema(description = "使用范围 1 针对店铺内所有商品 2 针对店铺内指定商品")
    private Integer useRange;

    @Schema(description = "开始时间")
    private LocalDateTime activeBeginTime;

    @Schema(description = "结束时间")
    private LocalDateTime activeEndTime;

    @Schema(description = "领取条件")
    private Integer receiveCondition;

    @Schema(description = "面额")
    private BigDecimal quota;

    @Schema(description = "限领/人")
    private Integer astrict;

    @Schema(description = "总数量")
    private Integer total;

    @Schema(description = "使用条件类型 0 不限 1 订单金额满", example = "2")
    private Integer useConditionType;

    @Schema(description = "订单金额")
    private BigDecimal orderAmount;

    @Schema(description = "使用时间类型 0 不限 1 限制天数 2 显示开始时间结束时间", example = "1")
    private Integer useTimeType;

    @Schema(description = "有限天数")
    private Integer useDays;

    @Schema(description = "有效期开始时间")
    private LocalDateTime validBeginTime;

    @Schema(description = "有效结束时间")
    private LocalDateTime validEndTime;

    @Schema(description = "创建者姓名", example = "芋艿")
    private String createName;
    @Schema(description = "优惠券使用商品List", example = "[]")
    private List<String> goodsList;
    @Schema(description = "优惠券定向用户", example = "[]")
    private List<String> userList;

}