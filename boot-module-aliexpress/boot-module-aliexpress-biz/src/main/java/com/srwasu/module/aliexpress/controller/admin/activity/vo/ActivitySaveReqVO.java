package com.srwasu.module.aliexpress.controller.admin.activity.vo;

import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 速卖通-店铺活动新增/修改 Request VO")
@Data
public class ActivitySaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21749")
    private Long id;
    @Schema(description = "队伍ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21749")
    private Long teamId;

    @Schema(description = "活动名称", example = "测试活动")
    private String name;

    @Schema(description = "店铺活动类型 1 限时限量 2  全店铺打折 3 店铺满立减", example = "2")
    private Integer type;

    @Schema(description = "开始时间")
    private LocalDateTime activeBeginTime;

    @Schema(description = "结束时间")
    private LocalDateTime activeEndTime;

    @Schema(description = "折扣率", example = "57")
    private BigDecimal discount;

    @Schema(description = "活动商品类型 1 全店铺满立减 2 商品满立减", example = "2")
    private Integer activeGoodsType;

    @Schema(description = "满减条件 多梯度满减 单层级满减")
    private Integer condition;

    @Schema(description = "梯度一（单层级满减）满减价", example = "9467")
    private BigDecimal firActualPrice;

    @Schema(description = "梯度一（单层级满减）减免价", example = "23964")
    private BigDecimal firDiscountPrice;

    @Schema(description = "梯度一满减价", example = "19914")
    private BigDecimal secActualPrice;

    @Schema(description = "梯度二减免价", example = "7656")
    private BigDecimal secDiscountPrice;

    @Schema(description = "梯度三满减价", example = "30207")
    private BigDecimal thiActualPrice;

    @Schema(description = "梯度三减免价", example = "10403")
    private BigDecimal thiDiscountPrice;

    @Schema(description = "活动关联商品IDs", example = "[]")
    private List<ActivityGoodsRefSaveReqVO> activityProductRefList;

}