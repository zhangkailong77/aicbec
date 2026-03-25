package com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "亚马逊管理后台 - 运费模板承运商新增/修改 Request VO")
@Data
public class FreightTemplateCarrierSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30884")
    private Integer id;

    @Schema(description = "模板id", example = "4837")
    private Integer freightTemplateId;

    @Schema(description = "服务类型,1仓到们 DPV", example = "2")
    private Integer type;

    @Schema(description = "详细配置")
    private String detailConfig;

    @Schema(description = "承运商")
    private String carrier;

    @Schema(description = "发往国家,用,隔开")
    private String country;

    @Schema(description = "计费类型", example = "1")
    private String chargeType;

    @Schema(description = "收费细则，运费比例")
    private BigDecimal chargingRulesProportion;

    @Schema(description = "送货时间最早")
    private Integer deliveryTimeMin;

    @Schema(description = "送货时间最晚")
    private Integer deliveryTimeMax;

}
