package com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-卖家信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SellerInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4858")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公司名称（中）", example = "张三")
    @ExcelProperty("公司名称（中）")
    private String companyCnhName;

    @Schema(description = "公司名称（英）", example = "李四")
    @ExcelProperty("公司名称（英）")
    private String companyEngName;

    @Schema(description = "企业法人（中）")
    @ExcelProperty("企业法人（中）")
    private String companyCnhLegalPerson;

    @Schema(description = "企业法人（英）")
    @ExcelProperty("企业法人（英）")
    private String companyEngLegalPerson;

    @Schema(description = "企业地址（中）")
    @ExcelProperty("企业地址（中）")
    private String companyCnhAddress;

    @Schema(description = "企业地址（英）")
    @ExcelProperty("企业地址（英）")
    private String companyEngAddress;

    @Schema(description = "商业类型", example = "1")
    @ExcelProperty("商业类型")
    private String companyBusinessType;

    @Schema(description = "公司创建时间")
    @ExcelProperty("公司创建时间")
    private LocalDateTime companyCreateTime;

    @Schema(description = "公司规模")
    @ExcelProperty("公司规模")
    private String companyScale;

    @Schema(description = "联系方式")
    @ExcelProperty("联系方式")
    private String telephone;

    @Schema(description = "传真")
    @ExcelProperty("传真")
    private String fax;

    @Schema(description = "邮件")
    @ExcelProperty("邮件")
    private String email;

    @Schema(description = "店铺名称（英）", example = "李四")
    @ExcelProperty("店铺名称（英）")
    private String storeEngName;

    @Schema(description = "店铺推广语")
    @ExcelProperty("店铺推广语")
    private String storeAd;

    @Schema(description = "店铺标志", example = "https://www.iocoder.cn")
    @ExcelProperty("店铺标志")
    private String storeLogoUrl;

    @Schema(description = "店铺介绍")
    @ExcelProperty("店铺介绍")
    private String storeIntroduce;


    @ExcelProperty("店铺关键词（店铺商品）")
    private String storeBuyKeyword;
    @Schema(description = "店铺关键词（店铺商品）")
    private List<String> storeBuyKeywords;

    @Schema(description = "店铺关键词（店铺服务）")

    private String storeSellKeyword;
    @ExcelProperty("店铺关键词（店铺服务）")
    private List<String> storeSellKeywords;

    @Schema(description = "店铺横幅url", example = "https://www.iocoder.cn")
    @ExcelProperty("店铺横幅url")
    private String storeBannerUrl;

    @Schema(description = "连接打开方式 0新窗口 1 当前窗口", example = "2")
    @ExcelProperty("连接打开方式 0新窗口 1 当前窗口")
    private Boolean storeBannerOpenType;

    @Schema(description = "创建者姓名", example = "张三")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 店铺样式
     */
    @Schema(description = "店铺样式", example = "")
    private String storeStyle;
    /**
     * 店铺配色
     */
    @Schema(description = "店铺配色", example = "")
    private String storeColorMatching;

}