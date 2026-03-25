package com.srwasu.module.b2b.controller.admin.businessopportunity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-rfq商机信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BusinessOpportunityRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8853")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "公司ID", example = "16741")
    @ExcelProperty("公司ID")
    private Integer comid;

    @Schema(description = "产品名称", example = "王五")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "产品详细信息的JSON格式")
    @ExcelProperty("产品详细信息的JSON格式")
    private String content;

    @Schema(description = "总报价座位数")
    @ExcelProperty("总报价座位数")
    private Integer quotationSeat;

    @Schema(description = " 剩余报价座位数")
    @ExcelProperty(" 剩余报价座位数")
    private Integer surplusQuotationSeat;

    @Schema(description = "类别ID")
    @ExcelProperty("类别ID")
    private String categoryIds;

    @Schema(description = "类别名称")
    @ExcelProperty("类别名称")
    private String categoryNames;

    @Schema(description = "采购类型", example = "1")
    @ExcelProperty("采购类型")
    private String purchaseType;

    @Schema(description = "其他采购类型")
    @ExcelProperty("其他采购类型")
    private String purchaseTypeOrther;

    @Schema(description = "定制类型")
    @ExcelProperty("定制类型")
    private String purchaseTypeCustomized;

    @Schema(description = "其他定制类型")
    @ExcelProperty("其他定制类型")
    private String purchaseTypeCustomizedOrther;

    @Schema(description = "采购目标")
    @ExcelProperty("采购目标")
    private String purchaseObjective;

    @Schema(description = "其他采购目标")
    @ExcelProperty("其他采购目标")
    private String purchaseObjectiveOrther;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private Integer num;

    @Schema(description = "件数")
    @ExcelProperty("件数")
    private String pieces;

    @Schema(description = "贸易条款")
    @ExcelProperty("贸易条款")
    private String tradeTerms;

    @Schema(description = "最大预算")
    @ExcelProperty("最大预算")
    private BigDecimal maxBudget;

    @Schema(description = "价格类型", example = "2")
    @ExcelProperty("价格类型")
    private String priceType;

    @Schema(description = "产品详细信息")
    @ExcelProperty("产品详细信息")
    private String details;

    @Schema(description = "文件附件")
    @ExcelProperty("文件附件")
    private String files;

    @Schema(description = "额外文件附件")
    @ExcelProperty("额外文件附件")
    private String filesTwo;

    @Schema(description = "邮件")
    @ExcelProperty("邮件")
    private String mail;

    @Schema(description = "目的地国家ID", example = "17932")
    @ExcelProperty("目的地国家ID")
    private Integer destinationCountryId;

    @Schema(description = "目的地国家")
    @ExcelProperty("目的地国家")
    private String destinationCountry;

    @Schema(description = "目的地国家图片URL")
    @ExcelProperty("目的地国家图片URL")
    private String destinationCountryImg;

    @Schema(description = "交付天数")
    @ExcelProperty("交付天数")
    private Integer deliveryDay;

    @Schema(description = "状态", example = "2")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "完整性")
    @ExcelProperty("完整性")
    private Integer integrity;

    @Schema(description = "支付类型", example = "2")
    @ExcelProperty("支付类型")
    private String payType;

    @Schema(description = "白名单号")
    @ExcelProperty("白名单号")
    private String whiteNo;

    @Schema(description = "公司名称", example = "李四")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "电子邮件")
    @ExcelProperty("电子邮件")
    private String email;

    @Schema(description = "公司电话")
    @ExcelProperty("公司电话")
    private String companyTel;

    @Schema(description = "负责人")
    @ExcelProperty("负责人")
    private String personCharge;

    @Schema(description = "个人图片")
    @ExcelProperty("个人图片")
    private String personImg;

    @Schema(description = "签名")
    @ExcelProperty("签名")
    private Integer sign;

    @Schema(description = "存在状态")
    @ExcelProperty("存在状态")
    private Integer isExist;

    @Schema(description = "创建时间戳")
    @ExcelProperty("创建时间戳")
    private LocalDateTime createTime;

    @Schema(description = "过期时间戳")
    @ExcelProperty("过期时间戳")
    private LocalDateTime overTime;

    @Schema(description = "个人姓名", example = "赵六")
    @ExcelProperty("个人姓名")
    private String personalName;

    @Schema(description = "头像图片URL")
    @ExcelProperty("头像图片URL")
    private String avatar;

}