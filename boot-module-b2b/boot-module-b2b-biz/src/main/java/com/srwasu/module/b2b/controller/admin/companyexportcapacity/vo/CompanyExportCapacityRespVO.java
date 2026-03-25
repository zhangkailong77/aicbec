package com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 公司外贸出口能力 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyExportCapacityRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15523")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "27277")
    @ExcelProperty("companyId")
    private Long comid;

    @Schema(description = "上一年销售额")
    @ExcelProperty("上一年销售额")
    private String salesAmount;

    @Schema(description = "出口比率")
    @ExcelProperty("出口比率")
    private String exportRatio;

    @Schema(description = "	最高比例")
    @ExcelProperty("	最高比例")
    private String topProportion;

    @Schema(description = "主要市场比例")
    @ExcelProperty("主要市场比例")
    private String proportion;

    @Schema(description = "出口年份")
    @ExcelProperty("出口年份")
    private Integer exportYears;

    @Schema(description = "添加客户案例")
    @ExcelProperty("添加客户案例")
    private Integer isAddCaseCustomers;

    @Schema(description = "外贸部门员工")
    @ExcelProperty("外贸部门员工")
    private String departmentStaff;

    @Schema(description = "是否能跨行业采购 0否 1:是")
    @ExcelProperty("是否能跨行业采购 0否 1:是")
    private Integer isCross;

    @Schema(description = "研发数量")
    @ExcelProperty("研发数量")
    private String researchNum;

    @Schema(description = "质检人员数量")
    @ExcelProperty("质检人员数量")
    private String qualityTestingNum;

    @Schema(description = "出口方式", example = "2")
    @ExcelProperty("出口方式")
    private Integer exportType;

    @Schema(description = "对外贸易经营者备案登记表编号")
    @ExcelProperty("对外贸易经营者备案登记表编号")
    private String registrationNo;

    @Schema(description = "登记表中公司名英文名", example = "赵六")
    @ExcelProperty("登记表中公司名英文名")
    private String registrationCompanyEnglishName;

    @Schema(description = "登记表图片")
    @ExcelProperty("登记表图片")
    private String registrationImg;

    @Schema(description = "出口港口")
    @ExcelProperty("出口港口")
    private String exportPort;

    @Schema(description = "备货期")
    @ExcelProperty("备货期")
    private Integer leadTime;

    @Schema(description = "海外办事处")
    @ExcelProperty("海外办事处")
    private Integer isOverseasBranch;

    @Schema(description = "交货条款")
    @ExcelProperty("交货条款")
    private String deliveryTerms;

    @Schema(description = "接受的付款货币")
    @ExcelProperty("接受的付款货币")
    private String paymentCurrency;

    @Schema(description = "接受的付款方式", example = "1")
    @ExcelProperty("接受的付款方式")
    private String payType;

    @Schema(description = "语言能力")
    @ExcelProperty("语言能力")
    private String language;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime createTime;

}