package com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "管理后台 - 海外办事处新增/修改 Request VO")
@Data
public class CompanyOverseasBranchSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7101")
    private Long id;

    @Schema(description = "公司id", example = "32448")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "8211")
    private Long exportCapacityId;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "省份")
    private String province;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "街道地址")
    private String streetAddress;

    @Schema(description = "联系电话")
    private String contactTel;

    @Schema(description = "职能")
    private String functional;

    @Schema(description = "负责人")
    private String personInCharge;

    @Schema(description = "工作人数")
    private Integer workPersonNum;

    @Schema(description = "房产/租赁证明")
    private String leaseCertificateImg;

    @Schema(description = "办公室照片")
    private String officeImg;

}