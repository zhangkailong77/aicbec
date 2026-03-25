package com.srwasu.module.tiktok.controller.admin.activityproducts.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - tiktok促销关联商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityProductsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24926")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "促销活动id", example = "22748")
    @ExcelProperty("促销活动id")
    private Long activityId;

    @Schema(description = "商品名称", example = "赵六")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "原价", example = "10880")
    @ExcelProperty("原价")
    private BigDecimal actualPrice;

    @Schema(description = "折扣值")
    @ExcelProperty("折扣值")
    private BigDecimal rate;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private Integer amount;

    @Schema(description = "0开启/1关闭")
    @ExcelProperty("0开启/1关闭")
    private Integer flag;

    @Schema(description = "总购买限制flag 0无限制1设定限制")
    @ExcelProperty("总购买限制flag 0无限制1设定限制")
    private Integer totalBuyFlag;

    @Schema(description = "总购买限定值")
    @ExcelProperty("总购买限定值")
    private Integer totalBuyLimit;

    @Schema(description = "折扣金额")
    @ExcelProperty("折扣金额")
    private BigDecimal rateMoney;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "商品ID")
    @ExcelProperty("商品ID")
    private String productIdNumber;

    @Schema(description = "买家购买限制flag 0无限制1设定限制")
    @ExcelProperty("买家购买限制flag 0无限制1设定限制")
    private Integer buyFlag;

    @Schema(description = "买家购买限定值")
    @ExcelProperty("买家购买限定值")
    private Integer buyLimit;

    @Schema(description = "产品等级，0产品级 1变化级")
    @ExcelProperty("产品等级，0产品级 1变化级")
    private Integer level;

    @Schema(description = "智能折扣选项，0未选 1选择", example = "26733")
    @ExcelProperty("智能折扣选项，0未选 1选择")
    private Integer smartDiscount;

}