package com.srwasu.module.amazon.controller.admin.advertises.vo;

import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import com.srwasu.module.amazon.dal.dataobject.keywords.KeywordsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Schema(description = "亚马逊管理后台 - 广告新增/修改 Request VO")
@Data
public class AdvertisesSaveReqVO {

    @Schema(description = "广告_商品关联数据", example = "[{sadas}]")
    private List<GoodsAdvertisesDO> goodsList;

    @Schema(description = "关键字数据", example = "[{sadas}]")
    private List<KeywordsDO> keywordList;

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13201")
    private Integer id;

    @Schema(description = "广告标题")
    private String title;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @Schema(description = "每日预算")
    private BigDecimal dailyBudget;

    @Schema(description = "定位，0自动投放。。。")
    private Integer position;

    @Schema(description = "广告组", example = "张三")
    private String groupName;

    @Schema(description = "默认竞价", example = "18578")
    private BigDecimal price;

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "类型,0否定类型", example = "1")
    private Integer type;

}
