package com.srwasu.module.aliexpress.controller.admin.activity.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-店铺活动分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ActivityPageReqVO extends PageParam {

    @Schema(description = "活动ID", example = "1")
    private String id;
    @Schema(description = "队伍ID", example = "1")
    private Long teamId;

    @Schema(description = "活动名称", example = "芋艿")
    private String name;

    @Schema(description = "店铺活动类型", example = "2")
    private Integer type;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime activeBeginTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime activeEndTime;

    @Schema(description = "折扣率", example = "57")
    private BigDecimal discount;

    @Schema(description = "活动商品类型 全店铺满立减 商品满立减", example = "2")
    private Integer activeGoodsType;

    @Schema(description = "满减条件 多梯度满减 单层级满减")
    private Integer condition;

    @Schema(description = "梯度一满减价", example = "9467")
    private BigDecimal firActualPrice;

    @Schema(description = "梯度一减免价", example = "23964")
    private BigDecimal firDiscountPrice;

    @Schema(description = "梯度一满减价", example = "19914")
    private BigDecimal secActualPrice;

    @Schema(description = "梯度二减免价", example = "7656")
    private BigDecimal secDiscountPrice;

    @Schema(description = "梯度三满减价", example = "30207")
    private BigDecimal thiActualPrice;

    @Schema(description = "梯度三减免价", example = "10403")
    private BigDecimal thiDiscountPrice;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

    private Long creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    private Date startTime;

}