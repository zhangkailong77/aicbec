package com.srwasu.module.amazon.controller.admin.coupons.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.GoodsCouponsRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 优惠券 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CouponsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5903")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "优惠券名称", example = "王五")
    @ExcelProperty("优惠券名称")
    private String name;

    @Schema(description = "折扣方式，0是百分比折扣，1是现金折扣", example = "1")
    @ExcelProperty("折扣方式，0是百分比折扣，1是现金折扣")
    private Integer discountType;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "折扣面额，百分比折扣null", example = "10871")
    @ExcelProperty("折扣面额，百分比折扣null")
    private BigDecimal cashDiscount;

    @Schema(description = "百分比折扣", example = "3365")
    @ExcelProperty("百分比折扣")
    private BigDecimal percentDiscount;

    @Schema(description = "优惠券条件，0只能使用一次，1可使用多次",example = "1")
    @ExcelProperty("优惠券条件，0只能使用一次，1可使用多次")
    private Integer discountCondition;

    @Schema(description = "预算")
    @ExcelProperty("预算")
    private BigDecimal budget;

    @Schema(description = "优惠券关键字")
    @ExcelProperty("优惠券关键字")
    private String keyword;

    @Schema(description = "优惠全体，优惠全体，0所有卖家，1所有买家，2学术，3家庭用户")
    @ExcelProperty("优惠全体，优惠全体，0所有卖家，1所有买家，2学术，3家庭用户")
    private Integer couponGroup;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date endTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @Schema(description = "优惠券_商品关联列表")
    private List<GoodsCouponsRespVO> goodsCouponsRespVOS;

}
