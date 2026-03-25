package com.srwasu.module.b2b.controller.admin.companyexhibition.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - 公司展会新增/修改 Request VO")
@Data
public class CompanyExhibitionSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23494")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "25688")
    @NotNull(message = "companyId不能为空")
    private Long comid;

    @Schema(description = "展会名称", example = "王五")
    private String exhibitionName;

    @Schema(description = "参展年份")
    private Integer exhibitionYear;

    @Schema(description = "展会月份")
    private Integer exhibitionMonth;

    @Schema(description = "展会国家")
    private String exhibitionCountry;

    @Schema(description = "展会详情")
    private String exhibitionContent;

    @Schema(description = "参展照片")
    private String exhibitionImg;

}