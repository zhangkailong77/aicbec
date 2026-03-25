package com.srwasu.module.b2b.controller.admin.promotionkeywords.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-外贸直通车-关键字分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionKeywordsPageReqVO extends PageParam {


    @Schema(description = "id集合")
    private List<Integer> id;


    @Schema(description = "点击率")
    private Integer clickRate;

    @Schema(description = "竞争力")
    private Integer competitivePower;

    @Schema(description = "成本")
    private Integer cost;

    @Schema(description = "曝光量")
    private Integer exposure;

    @Schema(description = "热度")
    private Integer heat;

    @Schema(description = "点击数")
    private Integer hits;

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "报价")
    private Integer offer;

    @Schema(description = "平均报价")
    private Integer offerAvg;

    @Schema(description = "推广ID", example = "10580")
    private Integer promoteId;

    @Schema(description = "排名")
    private Integer ranking;

    @Schema(description = "平均排名")
    private Integer rankingAvg;

    @Schema(description = "分数")
    private Integer score;

    @Schema(description = "SPU数量")
    private Integer spuNum;

    @Schema(description = "状态")
    private Integer state;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}