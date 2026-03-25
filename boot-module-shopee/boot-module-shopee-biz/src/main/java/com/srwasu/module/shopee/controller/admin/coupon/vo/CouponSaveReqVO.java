package com.srwasu.module.shopee.controller.admin.coupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - 优惠券新增/修改 Request VO")
@Data
public class CouponSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27067")
    private Long id;

    @Schema(description = "s_id", example = "2475")
    private Long sId;

    @Schema(description = "优惠券类型0商品1新买家优惠券2回购买家优惠券", example = "1")
    private Integer type;

    @Schema(description = "优惠券名称", example = "张三")
    private String name;

    @Schema(description = "优惠码")
    private String code;

    @Schema(description = "优惠券使用期限")
    private String useBeginTime;

    @Schema(description = "优惠券使用期限")
    private String useEndTime;

    @Schema(description = "奖励类型 0折扣 1shopee回扣", example = "1")
    private Integer rewardType;

    @Schema(description = "折扣类型 0折扣 1折扣金额")
    private Integer reward;

    @Schema(description = "折扣")
    private String rewardMoney;

    @Schema(description = "最高优惠金额")
    private String limitMax;

    @Schema(description = "最低消费金额")
    private String limitMin;

    @Schema(description = "可使用数量", example = "27299")
    private String count;

    @Schema(description = "每个买家的最大配额")
    private String quota;

    @Schema(description = "优惠券显示设置 0显示全部页面 1不要显示", example = "2")
    private Integer showType;

    @Schema(description = "coupon_goods_ids")
    private String couponGoodsIds;

    @Schema(description = "回购买家过去90天购买2次--90，2")
    private String shopParam;

    @Schema(description = "提早显示优惠券")
    private String earlyFlag;

    @Schema(description = "提早显示日期")
    private String earlyTime;

}