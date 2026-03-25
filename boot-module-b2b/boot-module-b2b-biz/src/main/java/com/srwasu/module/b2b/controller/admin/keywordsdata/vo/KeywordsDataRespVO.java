package com.srwasu.module.b2b.controller.admin.keywordsdata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-外贸直通车关键字数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class KeywordsDataRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25915")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "关键词")
    @ExcelProperty("关键词")
    private String keyword;

    @Schema(description = "搜索次数", example = "12450")
    @ExcelProperty("搜索次数")
    private Integer searchCount;

    @Schema(description = "购买竞争度")
    @ExcelProperty("购买竞争度")
    private Integer purchaseCompetition;

    @Schema(description = "保留价格", example = "26083")
    @ExcelProperty("保留价格")
    private BigDecimal reservePrice;

    @Schema(description = "搜索热度")
    @ExcelProperty("搜索热度")
    private Integer searchHot;

    @Schema(description = "购买数量", example = "13423")
    @ExcelProperty("购买数量")
    private Integer buyCount;

    @Schema(description = "平均价格")
    @ExcelProperty("平均价格")
    private BigDecimal priceAvg;

    @Schema(description = "SPU标题")
    @ExcelProperty("SPU标题")
    private String spuTitle;

    @Schema(description = "SPU图片")
    @ExcelProperty("SPU图片")
    private String spuImg;

    @Schema(description = "SPU ID", example = "9653")
    @ExcelProperty("SPU ID")
    private String spuId;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private Integer score;

    @Schema(description = "是否推广")
    @ExcelProperty("是否推广")
    private String inPromote;

    @Schema(description = "推荐原因")
    @ExcelProperty("推荐原因")
    private String reasons;

}