package com.srwasu.module.aliexpress.controller.admin.activity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-店铺活动新增/修改 Request VO")
@Data
public class ActivityGoodsRefSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6936")
    private Long id;

    @Schema(description = "商品id", example = "28412")
    private Long goodsId;

    @Schema(description = "活动id", example = "9005")
    private Long activityId;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

    /**
     * 商品数量
     */
    @Schema(description = "商品数量", example = "1")
    private Integer num;
    /**
     * 折扣率
     */
    @Schema(description = "商品折扣率", example = "99")
    private BigDecimal discount;

}