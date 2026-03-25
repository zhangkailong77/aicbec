package com.srwasu.module.b2b.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 公司实地认证新增/修改 Request VO")
@Data
public class SiteCertificationSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20114")
    private Long id;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "memberId", example = "26619")
    private Long comid;

    @Schema(description = "公司中文名称", example = "李四")
    private String enterpriseRegName;

    @Schema(description = "公司英文名称", example = "张三")
    private String enterpriseRegEnglishName;

    @Schema(description = "公司类型", example = "1")
    private String companyType;

    @Schema(description = "法人姓名")
    private String legalPerson;

    @Schema(description = "公司注册地址")
    private String address;

    @Schema(description = "注册资本")
    private Long regCapitalMoney;

    @Schema(description = "执照起始时间")
    private LocalDateTime licenseStartTime;

    @Schema(description = "执照截止时间")
    private LocalDateTime licenseEndTime;

    @Schema(description = "营业执照")
    private String businessLicenseImg;

    @Schema(description = "经营地址")
    private String businessAddress;

    @Schema(description = "公司注册地址英文")
    private String addressEnglish;

    @Schema(description = "经营地址英文")
    private String businessAddressEnglish;

    @Schema(description = "认证人姓名中文", example = "张三")
    private String certifierName;

    @Schema(description = "认证人手机号码")
    private String certifierPhone;

    @Schema(description = "认证人邮箱")
    private String certifierEmail;

    @Schema(description = "认证人职务")
    private String certifierPosition;

    @Schema(description = "认证人所在部门")
    private String department;

}
