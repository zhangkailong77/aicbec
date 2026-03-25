package com.srwasu.module.b2b.controller.admin.registrationinfo.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import com.alibaba.excel.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-AV认证 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RegistrationInfoRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "29190")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "用户的电子邮件")
    @ExcelProperty("用户的电子邮件")
    private String email;

    @Schema(description = "公司ID", example = "29852")
    @ExcelProperty("公司ID")
    private Integer comid;

    @Schema(description = "公司类型", example = "29852")
    @ExcelProperty("公司类型")
    private String companyType;

    @Schema(description = "企业名称（中文）", example = "王五")
    @ExcelProperty("企业名称（中文）")
    private String enterpriseRegName;

    @Schema(description = "企业名称（英文", example = "张三")
    @ExcelProperty("企业名称（英文")
    private String enterpriseRegEnglishName;

    @Schema(description = "注册国家")
    @ExcelProperty("注册国家")
    private String regCountry;

    @Schema(description = "企业地址（中文）")
    @ExcelProperty("企业地址（中文）")
    private String address;

    @Schema(description = "企业地址（英文）")
    @ExcelProperty("企业地址（英文）")
    private String addressEnglish;

    @Schema(description = "注册资本货币类型", example = "1")
    @ExcelProperty("注册资本货币类型")
    private String regCapitalMoneyType;

    @Schema(description = "注册资本金额")
    @ExcelProperty("注册资本金额")
    private BigDecimal regCapitalMoney;

    @Schema(description = "法定代表人姓名")
    @ExcelProperty("法定代表人姓名")
    private String legalPerson;

    @Schema(description = "法定代表人姓名（英文）")
    @ExcelProperty("法定代表人姓名（英文）")
    private String legalPersonEnglish;

    @Schema(description = "营业执照起始日期")
    @ExcelProperty("营业执照起始日期")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date licenseStartTime;

    @Schema(description = "营业执照结束日期")
    @ExcelProperty("营业执照结束日期")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date licenseEnTime;

    @Schema(description = "营业执照图片URL")
    @ExcelProperty("营业执照图片URL")
    private String businessLicenseImg;

    @Schema(description = " 经营国家")
    @ExcelProperty(" 经营国家")
    private String businessCountry;

    @Schema(description = "经营地址")
    @ExcelProperty("经营地址")
    private String businessAddress;

    @Schema(description = " 经营地址（英文）")
    @ExcelProperty(" 经营地址（英文）")
    private String businessAddressEnglish;

    @Schema(description = "上传营业场所证明的指示器")
    @ExcelProperty("上传营业场所证明的指示器")
    private String uploadBusinessSiteCertificate;

    @Schema(description = "出租方指示器")
    @ExcelProperty("出租方指示器")
    private Integer lessor;

    @Schema(description = "承租方指示器")
    @ExcelProperty("承租方指示器")
    private Integer tenantry;

    @Schema(description = "租赁证明信息")
    @ExcelProperty("租赁证明信息")
    private String leaseCertificate;

    @Schema(description = "鉴定人姓名", example = "王五")
    @ExcelProperty("鉴定人姓名")
    private String certifierName;

    @Schema(description = "鉴定人姓名（英文）")
    @ExcelProperty("鉴定人姓名（英文）")
    private String certifierNameEnglish;

    @Schema(description = "鉴定人性别")
    @ExcelProperty("鉴定人性别")
    private Integer certifierSex;

    @Schema(description = " 证件类型", example = "2")
    @ExcelProperty(" 证件类型")
    private String cardType;

    @Schema(description = " 证件号码")
    @ExcelProperty(" 证件号码")
    private String cardNumber;

    @Schema(description = "鉴定人电话")
    @ExcelProperty("鉴定人电话")
    private String certifierPhone;

    @Schema(description = "鉴定人电话号码")
    @ExcelProperty("鉴定人电话号码")
    private String certifierTel;

    @Schema(description = "鉴定人电子邮件")
    @ExcelProperty("鉴定人电子邮件")
    private String certifierEmail;

    @Schema(description = "鉴定人职位")
    @ExcelProperty("鉴定人职位")
    private String certifierPosition;

    @Schema(description = "鉴定人部门")
    @ExcelProperty("鉴定人部门")
    private String department;

    @Schema(description = "鉴定人职位（英文）")
    @ExcelProperty("鉴定人职位（英文）")
    private String certifierPositionEnglish;

    @Schema(description = "鉴定人部门（英文）")
    @ExcelProperty("鉴定人部门（英文）")
    private String departmentEnglish;

    @Schema(description = "创建时间戳")
    @ExcelProperty("创建时间戳")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

    private int flag;

}