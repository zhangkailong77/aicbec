package com.srwasu.module.aliexpress.controller.admin.activity.vo;

import com.srwasu.framework.common.pojo.PageResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-店铺活动 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21749")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "活动名称", example = "芋艿")
    @ExcelProperty("活动名称")
    private String name;

    @Schema(description = "店铺活动类型", example = "2")
    @ExcelProperty("店铺活动类型")
    private Integer type;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private LocalDateTime activeBeginTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private LocalDateTime activeEndTime;

    @Schema(description = "折扣率", example = "57")
    @ExcelProperty("折扣率")
    private BigDecimal discount;

    @Schema(description = "活动商品类型 全店铺满立减 商品满立减", example = "2")
    @ExcelProperty("活动商品类型 全店铺满立减 商品满立减")
    private Integer activeGoodsType;

    @Schema(description = "满减条件 多梯度满减 单层级满减")
    @ExcelProperty("满减条件 多梯度满减 单层级满减")
    private Integer condition;

    @Schema(description = "梯度一满减价", example = "9467")
    @ExcelProperty("梯度一满减价")
    private BigDecimal firActualPrice;

    @Schema(description = "梯度一减免价", example = "23964")
    @ExcelProperty("梯度一减免价")
    private BigDecimal firDiscountPrice;

    @Schema(description = "梯度一满减价", example = "19914")
    @ExcelProperty("梯度一满减价")
    private BigDecimal secActualPrice;

    @Schema(description = "梯度二减免价", example = "7656")
    @ExcelProperty("梯度二减免价")
    private BigDecimal secDiscountPrice;

    @Schema(description = "梯度三满减价", example = "30207")
    @ExcelProperty("梯度三满减价")
    private BigDecimal thiActualPrice;

    @Schema(description = "梯度三减免价", example = "10403")
    @ExcelProperty("梯度三减免价")
    private BigDecimal thiDiscountPrice;

    @Schema(description = "创建者姓名", example = "王五")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "状态 0 未开始 1 进行中 2 已结束")
    @ExcelProperty("状态")
    private Integer status;


}