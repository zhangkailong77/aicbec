package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-商品规格-最小存货单位 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsSpecsSkuRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2827")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "规格详情")
    @ExcelProperty("规格详情")
    private String content;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private Integer stock;

    @Schema(description = "原价", example = "25752")
    @ExcelProperty("原价")
    private BigDecimal originalPrice;

    @Schema(description = "现价", example = "18823")
    @ExcelProperty("现价")
    private BigDecimal currentPrice;

    @Schema(description = "商品规格主键", example = "20906")
    @ExcelProperty("商品规格主键")
    private Long specsId;

    @Schema(description = "商品主键", example = "21441")
    @ExcelProperty("商品主键")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}