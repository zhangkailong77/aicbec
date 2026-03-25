package com.srwasu.module.tiktok.controller.admin.activitygift.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - tiktok促销活动创建赠送礼物关联新增/修改 Request VO")
@Data
public class ActivityGiftSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23516")
    private Integer id;

    @Schema(description = "购买数量达标即可获得礼物", example = "7326")
    private Integer count;

    @Schema(description = "促销活动id", example = "1217")
    private Long activityId;

    @Schema(description = "商品名称", example = "赵六")
    private String productName;

    @Schema(description = "变体名称，比如32g 64g 128g")
    private String variation;

    @Schema(description = "原价", example = "29708")
    private BigDecimal actualPrice;

    @Schema(description = "库存")
    private BigDecimal amount;

    @Schema(description = "每个订单索赔数量")
    private Integer claimPerOrder;

    @Schema(description = "总索赔限额")
    private BigDecimal totalClaim;

    @Schema(description = "状态 0未使用 1可使用", example = "1")
    private Integer status;

    @Schema(description = "等级 1和2级")
    private Integer level;

}