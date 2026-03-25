package com.srwasu.module.lazada.controller.admin.earlybird.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - lazada早鸟价 Response VO")
@Data
public class EarlyBirdPriceRespVO {

    @Schema(description = "商品ID", required = true)
    private Long id;

    @Schema(description = "折扣价", required = true)
    private String discountPrice;

    @Schema(description = "享受促销的商品", required = true)
    private String promoProduct;

    @Schema(description = "店铺ID")
    private Long sId;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
