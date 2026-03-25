package com.srwasu.module.b2b.controller.admin.keywordsdata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - b2b-外贸直通车关键字数据新增/修改 Request VO")
@Data
public class KeywordsDataSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25915")
    private Long id;

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "搜索次数", example = "12450")
    private Integer searchCount;

    @Schema(description = "购买竞争度")
    private Integer purchaseCompetition;

    @Schema(description = "保留价格", example = "26083")
    private BigDecimal reservePrice;

    @Schema(description = "搜索热度")
    private Integer searchHot;

    @Schema(description = "购买数量", example = "13423")
    private Integer buyCount;

    @Schema(description = "平均价格")
    private BigDecimal priceAvg;

    @Schema(description = "SPU标题")
    private String spuTitle;

    @Schema(description = "SPU图片")
    private String spuImg;

    @Schema(description = "SPU ID", example = "9653")
    private String spuId;

    @Schema(description = "分数")
    private Integer score;

    @Schema(description = "是否推广")
    private String inPromote;

    @Schema(description = "推荐原因")
    private String reasons;

}