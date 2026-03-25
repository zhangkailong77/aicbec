package com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "亚马逊管理后台 - 运费模板承运商 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FreightTemplateCarrierRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30884")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "模板id", example = "4837")
    @ExcelProperty("模板id")
    private Integer freightTemplateId;

    @Schema(description = "服务类型,1仓到们 DPV", example = "2")
    @ExcelProperty("服务类型,1仓到们 DPV")
    private Integer type;

    @Schema(description = "详细配置")
    @ExcelProperty("详细配置")
    private String detailConfig;

    @Schema(description = "承运商")
    @ExcelProperty("承运商")
    private String carrier;

    @Schema(description = "发往国家,用,隔开")
    @ExcelProperty("发往国家,用,隔开")
    private String country;

    @Schema(description = "计费类型", example = "1")
    @ExcelProperty("计费类型")
    private String chargeType;

    @Schema(description = "收费细则，运费比例")
    @ExcelProperty("收费细则，运费比例")
    private BigDecimal chargingRulesProportion;

    @Schema(description = "送货时间最早")
    @ExcelProperty("送货时间最早")
    private Integer deliveryTimeMin;

    @Schema(description = "送货时间最晚")
    @ExcelProperty("送货时间最晚")
    private Integer deliveryTimeMax;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
