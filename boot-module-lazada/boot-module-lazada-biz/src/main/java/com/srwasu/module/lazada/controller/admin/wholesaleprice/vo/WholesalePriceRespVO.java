package com.srwasu.module.lazada.controller.admin.wholesaleprice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - lazada批发价格 Response VO")
@Data
public class WholesalePriceRespVO {

    @Schema(description = "id", example = "15753")
    private Long id;

    @Schema(description = "s_id", example = "31892")
    private Long sId;

    @Schema(description = "批发促销名称", example = "批发促销活动")
    private String name;

    @Schema(description = "批发促销使用期限开始时间")
    private LocalDateTime useBeginTime;

    @Schema(description = "批发促销使用期限结束时间")
    private LocalDateTime useEndTime;

    @Schema(description = "梯度价格列表")
    private List<PriceTier> priceTiers;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "更新者")
    private String updater;

    @Schema(description = "是否删除", example = "0")
    private Boolean deleted;

    @Schema(description = "状态", example = "0")
    private Integer status;

    @Data
    public static class PriceTier {
        @Schema(description = "最小数量", example = "10")
        private Integer minQuantity;

        @Schema(description = "价格", example = "50.0")
        private Double price;
    }
}
