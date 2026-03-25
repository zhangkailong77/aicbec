package com.srwasu.module.b2b.controller.admin.companyfactory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 公司合作厂家新增/修改 Request VO")
@Data
public class CompanyFactorySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6501")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "1319")
    @NotNull(message = "companyId不能为空")
    private Long comid;

    @Schema(description = "工厂名", example = "李四")
    private String factoryName;

    @Schema(description = "合同")
    private String contract;

    @Schema(description = "合作年限")
    private Integer cooperationYears;

    @Schema(description = "上年合作金额")
    private String cooperationAmount;

    @Schema(description = "合作工厂供应详细")
    private String detail;

}