package com.srwasu.module.b2b.controller.admin.promotionkeywords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-外贸直通车-关键字 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PromotionKeywordsRespVO {

    @Schema(description = "id", example = "23621")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "点击率")
    @ExcelProperty("点击率")
    private Integer clickRate;

    @Schema(description = "竞争力")
    @ExcelProperty("竞争力")
    private Integer competitivePower;

    @Schema(description = "成本")
    @ExcelProperty("成本")
    private Integer cost;

    @Schema(description = "曝光量")
    @ExcelProperty("曝光量")
    private Integer exposure;

    @Schema(description = "热度")
    @ExcelProperty("热度")
    private Integer heat;

    @Schema(description = "点击数")
    @ExcelProperty("点击数")
    private Integer hits;

    @Schema(description = "关键词")
    @ExcelProperty("关键词")
    private String keyword;

    @Schema(description = "报价")
    @ExcelProperty("报价")
    private Integer offer;

    @Schema(description = "平均报价")
    @ExcelProperty("平均报价")
    private Integer offerAvg;

    @Schema(description = "推广ID", example = "10580")
    @ExcelProperty("推广ID")
    private Integer promoteId;

    @Schema(description = "排名")
    @ExcelProperty("排名")
    private Integer ranking;

    @Schema(description = "平均排名")
    @ExcelProperty("平均排名")
    private Integer rankingAvg;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private Integer score;

    @Schema(description = "SPU数量")
    @ExcelProperty("SPU数量")
    private Integer spuNum;

    @Schema(description = "状态")
    @ExcelProperty("状态")
    private Integer state;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}