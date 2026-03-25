package com.srwasu.module.lazada.controller.admin.coupon.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada优惠券分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CouponPageReqVO extends PageParam {

    @Schema(description = "s_id", example = "31892")
    private Long sId;

    @Schema(description = "优惠券类型 0商品 1新买家优惠券 2回购买家优惠券 3商店优惠券", example = "2")
    private Integer type;

    @Schema(description = "优惠券名称", example = "赵六")
    private String name;

    @Schema(description = "优惠码")
    private String code;

    @Schema(description = "优惠券使用期限开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] useBeginTime;  // 修改为 LocalDateTime[]

    @Schema(description = "优惠券使用期限结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] useEndTime;    // 修改为 LocalDateTime[]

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

    @Schema(description = "可使用数量", example = "23115")
    private String count;

    @Schema(description = "每个买家的最大配额")
    private String quota;

    @Schema(description = "优惠券显示设置 0显示全部页面 1不要显示", example = "2")
    private Integer showType;

    @Schema(description = "coupon_goods_ids")
    private String couponGoodsIds;

    @Schema(description = "回购买家过去90天购买2次--90,2")
    private String shopParam;

    @Schema(description = "提早显示优惠券")
    private String earlyFlag;

    @Schema(description = "提早显示日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] earlyTime;     // 修改为 LocalDateTime[]

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    private Integer status;

}
