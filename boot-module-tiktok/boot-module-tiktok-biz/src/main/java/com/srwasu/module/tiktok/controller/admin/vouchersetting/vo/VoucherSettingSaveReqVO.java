package com.srwasu.module.tiktok.controller.admin.vouchersetting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - tiktok优惠券设置新增/修改 Request VO")
@Data
public class VoucherSettingSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "32719")
    private Integer id;

    @Schema(description = "促销活动id", example = "4926")
    private Integer activityId;

    @Schema(description = "0是优惠金额，1是折扣百分比", example = "1")
    private Integer type;

    @Schema(description = "优惠金额")
    private BigDecimal money;

    @Schema(description = "最低消费类型 0具体消费 1无限制", example = "1")
    private Integer miniSpendType;

    @Schema(description = "最低消费值")
    private BigDecimal minSpend;

    @Schema(description = "使用数量")
    private Integer usageQuantity;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "索赔数量")
    private Integer claims;

    @Schema(description = "最大折扣值类型 0具体值 1无限制", example = "2")
    private Integer maxDiscountType;

    @Schema(description = "最大折扣值", example = "21311")
    private BigDecimal maxDiscount;

}