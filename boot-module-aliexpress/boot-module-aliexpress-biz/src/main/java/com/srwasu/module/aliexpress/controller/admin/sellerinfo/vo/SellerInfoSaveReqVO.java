package com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 速卖通-卖家信息新增/修改 Request VO")
@Data
public class SellerInfoSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4858")
    private Long id;

    @Schema(description = "公司名称（中）", example = "张三")
    private String companyCnhName;

    @Schema(description = "公司名称（英）", example = "李四")
    private String companyEngName;

    @Schema(description = "企业法人（中）")
    private String companyCnhLegalPerson;

    @Schema(description = "企业法人（英）")
    private String companyEngLegalPerson;

    @Schema(description = "企业地址（中）")
    private String companyCnhAddress;

    @Schema(description = "企业地址（英）")
    private String companyEngAddress;

    @Schema(description = "商业类型", example = "1")
    private String companyBusinessType;

    @Schema(description = "公司创建时间")
    private LocalDateTime companyCreateTime;

    @Schema(description = "公司规模")
    private String companyScale;

    @Schema(description = "联系方式")
    private String telephone;

    @Schema(description = "传真")
    private String fax;

    @Schema(description = "邮件")
    private String email;

    @Schema(description = "店铺名称（英）", example = "李四")
    private String storeEngName;

    @Schema(description = "店铺推广语")
    private String storeAd;

    @Schema(description = "店铺标志", example = "https://www.iocoder.cn")
    private String storeLogoUrl;

    @Schema(description = "店铺介绍")
    private String storeIntroduce;


    private String storeBuyKeyword;
    @Schema(description = "店铺关键词（店铺商品）List",example = "['111','2222']")
    private List<String> storeBuyKeywords;

    private String storeSellKeyword;
    @Schema(description = "店铺关键词（店铺服务）List",example = "['111','2222']")
    private List<String> storeSellKeywords;

    @Schema(description = "店铺横幅url", example = "https://www.iocoder.cn")
    private String storeBannerUrl;

    @Schema(description = "连接打开方式 0新窗口 1 当前窗口", example = "2")
    private Boolean storeBannerOpenType;

    @Schema(description = "创建者姓名", example = "张三")
    private String createName;

    /**
     * 店铺样式
     */
    @Schema(description = "店铺样式", example = "1")
    private String storeStyle;
    /**
     * 店铺配色
     */
    @Schema(description = "店铺配色", example = "#FFFFFF")
    private String storeColorMatching;

}