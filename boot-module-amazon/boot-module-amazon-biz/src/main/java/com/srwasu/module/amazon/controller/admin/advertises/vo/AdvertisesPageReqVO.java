package com.srwasu.module.amazon.controller.admin.advertises.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 广告分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AdvertisesPageReqVO extends PageParam {

    @Schema(description = "广告标题")
    private String title;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date[] startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date[] endTime;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "每日预算")
    private BigDecimal dailyBudget;

    @Schema(description = "定位，0自动投放。。。")
    private Integer position;

    @Schema(description = "广告组", example = "张三")
    private String groupName;

    @Schema(description = "默认竞价", example = "18578")
    private BigDecimal price;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date[] createTime;

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "类型,0否定类型", example = "1")
    private Integer type;

}
