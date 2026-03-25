package com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 运费模板承运商分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FreightTemplateCarrierPageReqVO extends PageParam {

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
