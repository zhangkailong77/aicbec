package com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;


@Schema(description = "管理后台 - 公司外贸出口能力新增/修改 Request VO")
@Data
public class CompanyExportCapacitySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15523")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "27277")
    @NotNull(message = "companyId不能为空")
    private Long comid;

    @Schema(description = "上一年销售额")
    private String salesAmount;

    @Schema(description = "出口比率")
    private String exportRatio;

    @Schema(description = "	最高比例")
    private String topProportion;

    @Schema(description = "主要市场比例")
    private String proportion;

    @Schema(description = "出口年份")
    private Integer exportYears;

    @Schema(description = "添加客户案例")
    private Integer isAddCaseCustomers;

    @Schema(description = "外贸部门员工")
    private String departmentStaff;

    @Schema(description = "是否能跨行业采购 0否 1:是")
    private Integer isCross;

    @Schema(description = "研发数量")
    private String researchNum;

    @Schema(description = "质检人员数量")
    private String qualityTestingNum;

    @Schema(description = "出口方式", example = "2")
    private Integer exportType;

    @Schema(description = "对外贸易经营者备案登记表编号")
    private String registrationNo;

    @Schema(description = "登记表中公司名英文名", example = "赵六")
    private String registrationCompanyEnglishName;

    @Schema(description = "登记表图片")
    private String registrationImg;

    @Schema(description = "出口港口")
    private String exportPort;

    @Schema(description = "备货期")
    private Integer leadTime;

    @Schema(description = "海外办事处")
    private Integer isOverseasBranch;

    @Schema(description = "交货条款")
    private String deliveryTerms;

    @Schema(description = "接受的付款货币")
    private String paymentCurrency;

    @Schema(description = "接受的付款方式", example = "1")
    private String payType;

    @Schema(description = "语言能力")
    private String language;

}