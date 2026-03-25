package com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 海外办事处 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyOverseasBranchRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7101")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "公司id", example = "32448")
    @ExcelProperty("公司id")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "8211")
    @ExcelProperty("exportCapacityId")
    private Long exportCapacityId;

    @Schema(description = "国家")
    @ExcelProperty("国家")
    private String country;

    @Schema(description = "省份")
    @ExcelProperty("省份")
    private String province;

    @Schema(description = "城市")
    @ExcelProperty("城市")
    private String city;

    @Schema(description = "街道地址")
    @ExcelProperty("街道地址")
    private String streetAddress;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String contactTel;

    @Schema(description = "职能")
    @ExcelProperty("职能")
    private String functional;

    @Schema(description = "负责人")
    @ExcelProperty("负责人")
    private String personInCharge;

    @Schema(description = "工作人数")
    @ExcelProperty("工作人数")
    private Integer workPersonNum;

    @Schema(description = "房产/租赁证明")
    @ExcelProperty("房产/租赁证明")
    private String leaseCertificateImg;

    @Schema(description = "办公室照片")
    @ExcelProperty("办公室照片")
    private String officeImg;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}