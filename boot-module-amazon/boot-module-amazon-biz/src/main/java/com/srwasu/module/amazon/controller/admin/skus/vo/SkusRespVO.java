package com.srwasu.module.amazon.controller.admin.skus.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;
import java.util.*;
import java.math.BigDecimal;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.*;

@Schema(description = "亚马逊管理后台 - 商品规格 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SkusRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4891")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "库存id", example = "19939")
    @ExcelProperty("库存id")
    private Integer goodsId;

    @Schema(description = "规格,使用,隔开")
    @ExcelProperty("规格,使用,隔开")
    private String skuContent;

    @Schema(description = "规格值,使用,隔开")
    @ExcelProperty("规格值,使用,隔开")
    private String skuValue;

    @Schema(description = "库存容量")
    @ExcelProperty("库存容量")
    private Integer stock;

    @Schema(description = "价格", example = "8971")
    @ExcelProperty("价格")
    private BigDecimal price;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
