package com.srwasu.module.b2b.controller.admin.promotion.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-P4P外贸直通车分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionPageReqVO extends PageParam {

    @Schema(description = "应用标题")
    private String appTilt;

    @Schema(description = "自动更新")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] autoUpdate;

    @Schema(description = "自动更新规则")
    private String autoUpdateRule;

    @Schema(description = "出价类型", example = "2")
    private String bidType;

    @Schema(description = "点击抓取流")
    private String bitGrabbingFlow;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "类别ID", example = "30313")
    private Integer categoryId;

    @Schema(description = "点击率")
    private Integer clickRate;

    @Schema(description = "点击量")
    private Integer clickVolume;

    @Schema(description = "公司ID", example = "11257")
    private Integer comId;

    @Schema(description = "每日预算")
    private Integer dayBudget;

    @Schema(description = "每日预算开关")
    private String dayBudgetSwitch;

    @Schema(description = "曝光量")
    private Integer exposure;

    @Schema(description = "扩展匹配")
    private String extendedMatch;

    @Schema(description = "是否采纳")
    private String isAdopt;

    @Schema(description = "是否内部")
    private String isInner;

    @Schema(description = "是否SPU工作台")
    private String isSpuWorkBench;

    @Schema(description = "关键词数量")
    private Integer keywordsNum;

    @Schema(description = "手动竞价")
    private String manualBidding;

    @Schema(description = "营销类型", example = "2")
    private String marketingType;

    @Schema(description = "多语言")
    private String multilingual;

    @Schema(description = "优化系数")
    private String premiumCoefficient;

    @Schema(description = "产品数量")
    private Integer productNum;

    @Schema(description = "推广关键词ids")
    private String promoteKeywordDos;

    @Schema(description = "推广SPU DOS")
    private String promoteSpuDos;

    @Schema(description = "屏蔽词")
    private String shieldingWords;

    @Schema(description = "智能图片")
    private String smartImg;

    @Schema(description = "智能标题")
    private String smartTitle;

    @Schema(description = "花费")
    private Integer spend;

    @Schema(description = "平均花费")
    private Integer spendAvg;

    @Schema(description = "实际花费")
    private Integer spendReality;

    @Schema(description = "SPU范围")
    private String spuRange;

    @Schema(description = "状态")
    private String state;

    @Schema(description = "目标排名")
    private String targetRanking;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "类型", example = "2")
    private String type;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "创建人")
    private String creator;


    @Schema(description = "开始时间", example = "13274")
    private String beginTime;

    @Schema(description = "结束时间", example = "13274")
    private String endTime;

}