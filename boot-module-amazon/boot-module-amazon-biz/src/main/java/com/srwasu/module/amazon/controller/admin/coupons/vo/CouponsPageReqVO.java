package com.srwasu.module.amazon.controller.admin.coupons.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 优惠券分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CouponsPageReqVO extends PageParam {

    @Schema(description = "优惠券名称", example = "王五")
    private String name;

    @Schema(description = "折扣方式，0是百分比折扣，1是现金折扣", example = "1")
    private Integer discountType;

    @Schema(description = "折扣面额，百分比折扣null", example = "10871")
    private BigDecimal cashDiscount;

    @Schema(description = "百分比折扣", example = "3365")
    private BigDecimal percentDiscount;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "优惠券条件，0只能使用一次，1可使用多次",example = "1")
    private Integer discountCondition;

    @Schema(description = "预算")
    private BigDecimal budget;

    @Schema(description = "优惠券关键字")
    private String keyword;

    @Schema(description = "优惠全体，优惠全体，0所有卖家，1所有买家，2学术，3家庭用户")
    private Integer couponGroup;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] endTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
