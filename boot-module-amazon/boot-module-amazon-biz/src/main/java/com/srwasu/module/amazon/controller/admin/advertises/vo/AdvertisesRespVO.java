package com.srwasu.module.amazon.controller.admin.advertises.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.GoodsAdvertisesRespVO;
import com.srwasu.module.amazon.controller.admin.keywords.vo.KeywordsRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 广告 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AdvertisesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13201")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "广告标题")
    @ExcelProperty("广告标题")
    private String title;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @Schema(description = "每日预算")
    @ExcelProperty("每日预算")
    private BigDecimal dailyBudget;

    @Schema(description = "定位，0自动投放。。。")
    @ExcelProperty("定位，0自动投放。。。")
    private Integer position;

    @Schema(description = "广告组", example = "张三")
    @ExcelProperty("广告组")
    private String groupName;

    @Schema(description = "默认竞价", example = "18578")
    @ExcelProperty("默认竞价")
    private BigDecimal price;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

    @Schema(description = "关键词")
    @ExcelProperty("关键词")
    private String keyword;

    @Schema(description = "类型,0否定类型", example = "1")
    @ExcelProperty("类型,0否定类型")
    private Integer type;

    @Schema(description = "广告_商品关联数据", example = "[{sadas}]")
    private List<GoodsAdvertisesRespVO> goodsList;

    @Schema(description = "关键字数据", example = "[{sadas}]")
    private List<KeywordsRespVO> keywordList;
}
