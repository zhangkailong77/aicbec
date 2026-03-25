package com.srwasu.module.lazada.controller.admin.earlybird.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 早鸟价活动新增/修改 Request VO")
@Data
public class EarlyBirdPriceSaveReqVO {

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31892")
    private Long sId;

    @Schema(description = "商品信息", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProductInfo> products;

    @Data
    public static class ProductInfo {

        @Schema(description = "商品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30248")
        private Long id;

        @Schema(description = "折扣价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "50.00")
        private BigDecimal discountPrice;

        @Schema(description = "促销商品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1100")
        private Integer promoProduct;
    }
}
