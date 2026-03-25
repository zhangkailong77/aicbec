package com.srwasu.module.b2b.controller.admin.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.alibaba.excel.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公司基本信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11818")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "公司名称", example = "李四")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "公司注册地")
    @ExcelProperty("公司注册地")
    private String country;

    @Schema(description = "公司运营地址")
    @ExcelProperty("公司运营地址")
    private String address;

    @Schema(description = "街道地址")
    @ExcelProperty("街道地址")
    private String area;

    @Schema(description = "主营类型")
    @ExcelProperty("主营类型")
    private String businessModel;

    @Schema(description = "主营业务")
    @ExcelProperty("主营业务")
    private String mainBusiness;

    @Schema(description = "更多经营产品")
    @ExcelProperty("更多经营产品")
    private String businessProduct;

    @Schema(description = "公司注册年份")
    @ExcelProperty("公司注册年份")
    private String companyRegYear;

    @Schema(description = "公司员工总数")
    @ExcelProperty("公司员工总数")
    private String staffNum;

    @Schema(description = "公司网址")
    @ExcelProperty("公司网址")
    private String companyWebsite;

    @Schema(description = "法人代表", example = "赵六")
    @ExcelProperty("法人代表")
    private String englishName;

    @Schema(description = "办公面积")
    @ExcelProperty("办公面积")
    private String officeSpace;

    @Schema(description = "核心优势")
    @ExcelProperty("核心优势")
    private String advantages;

    @Schema(description = "审核状态:默认为 0:暂存 1:审核中 2:已生效", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("审核状态:默认为 0:暂存 1:审核中 2:已生效")
    private Integer status;

    @Schema(description = "合作工厂id", example = "3984")
    @ExcelProperty("合作工厂id")
    private String teamFactoryId;

    @Schema(description = "客户合作案例id")
    @ExcelProperty("客户合作案例id")
    private String customerCase;

    @Schema(description = "海外办事处id")
    @ExcelProperty("海外办事处id")
    private String overseasBranch;

    @Schema(description = "公司标志")
    @ExcelProperty("公司标志")
    private String companyLogo;

    @Schema(description = "公司详细信息")
    @ExcelProperty("公司详细信息")
    private String 
companyDetails;

    @Schema(description = "公司形象展示图")
    @ExcelProperty("公司形象展示图")
    private String companyDisplayImage;

    @Schema(description = "公司展会id")
    @ExcelProperty("公司展会id")
    private String companyExhibition;

    @Schema(description = "经营模式")
    @ExcelProperty("经营模式")
    private String managementModel;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date createTime;

}