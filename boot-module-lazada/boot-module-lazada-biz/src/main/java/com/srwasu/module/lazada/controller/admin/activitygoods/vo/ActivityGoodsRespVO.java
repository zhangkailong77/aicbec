package com.srwasu.module.lazada.controller.admin.activitygoods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - lazada促销关联商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityGoodsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13730")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "折扣活动id", example = "5076")
    @ExcelProperty("折扣活动id")
    private Long activityId;

    @Schema(description = "颜色")
    @ExcelProperty("颜色")
    private String color;

    @Schema(description = "商品名称", example = "王五")
    @ExcelProperty("商品名称")
    private String goodName;

    @Schema(description = "原价", example = "17180")
    @ExcelProperty("原价")
    private String actualPrice;

    @Schema(description = "售价", example = "235")
    @ExcelProperty("售价")
    private String price;

    @Schema(description = "折扣")
    @ExcelProperty("折扣")
    private String rate;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private String amount;

    @Schema(description = "促销库存")
    @ExcelProperty("促销库存")
    private String promotionAmount;

    @Schema(description = "0开启/1关闭")
    @ExcelProperty("0开启/1关闭")
    private Integer flag;

    @Schema(description = "购买限制flag0无限制1设定限制")
    @ExcelProperty("购买限制flag0无限制1设定限制")
    private Integer buyFlag;

    @Schema(description = "购买限定值")
    @ExcelProperty("购买限定值")
    private Integer buyLimit;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String specifications;

    @Schema(description = "折扣金额")
    @ExcelProperty("折扣金额")
    private String rateMoney;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "图片")
    @ExcelProperty("图片")
    private String img;

    @Schema(description = "出货天数")
    @ExcelProperty("出货天数")
    private String shippingDays;

    @Schema(description = "主要商品id")
    @ExcelProperty("主要商品id")
    private String mainProduct;

    @Schema(description = "商品id", example = "10575")
    @ExcelProperty("商品id")
    private String productId;

}