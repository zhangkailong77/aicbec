package com.srwasu.module.amazon.controller.admin.coupons.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 优惠券新增/修改 Request VO")
@Data
public class CouponsSaveReqVO {

    @Schema(description = "优惠券_商品关联数据", example = "[{sadas}]")
    private List<GoodsCouponsDO> goodsList;
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5903")
    private Integer id;

    @Schema(description = "优惠券名称", example = "王五")
    private String name;

    @Schema(description = "折扣方式，0是百分比折扣，1是现金折扣", example = "1")
    private Integer discountType;

    @Schema(description = "折扣面额，百分比折扣null", example = "10871")
    private BigDecimal cashDiscount;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "百分比折扣", example = "3365")
    private BigDecimal percentDiscount;

    @Schema(description = "优惠券条件，0只能使用一次，1可使用多次",example = "1")
    private Integer discountCondition;

    @Schema(description = "预算")
    private BigDecimal budget;

    @Schema(description = "优惠券关键字")
    private String keyword;

    @Schema(description = "优惠全体，优惠全体，0所有卖家，1所有买家，2学术，3家庭用户")
    private Integer couponGroup;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date endTime;

}
