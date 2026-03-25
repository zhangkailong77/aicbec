package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-店铺优惠券分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CouponPageReqVO extends PageParam {
    @Schema(description = "优惠券ID", example = "1")
    private Integer id;
    @Schema(description = "团队ID", example = "1")
    private Long teamId;
    @Schema(description = "活动名称", example = "测试优惠券")
    private String name;

    @Schema(description = "优惠券活动类型  1 领取型优惠券活动 2 定向发放型优惠券活动 3 秒抢优惠券活动 4 聚人气优惠券活动", example = "2")
    private Integer type;

    @Schema(description = "使用范围")
    private Integer useRange;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime activeBeginTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime activeEndTime;

    @Schema(description = "领取条件")
    private Integer receiveCondition;

    @Schema(description = "面额")
    private Integer quota;

    @Schema(description = "限领/人")
    private Integer astrict;

    @Schema(description = "总数量")
    private Integer total;

    @Schema(description = "使用条件类型", example = "2")
    private Integer useConditionType;

    @Schema(description = "订单金额")
    private Integer orderAmount;

    @Schema(description = "使用时间类型", example = "1")
    private Integer useTimeType;

    @Schema(description = "有限天数")
    private Integer useDays;

    @Schema(description = "有效期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] validBeginTime;

    @Schema(description = "有效结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] validEndTime;

    @Schema(description = "创建者姓名", example = "芋艿")
    private String createName;

    private Long creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    private Date startTime;

}