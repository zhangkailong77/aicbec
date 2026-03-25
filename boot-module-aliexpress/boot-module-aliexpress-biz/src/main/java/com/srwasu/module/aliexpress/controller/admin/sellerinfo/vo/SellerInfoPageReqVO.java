package com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-卖家信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SellerInfoPageReqVO extends PageParam {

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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] companyCreateTime;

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

    @Schema(description = "店铺关键词（店铺商品）")
    private String storeBuyKeyword;

    @Schema(description = "店铺关键词（店铺服务）")
    private String storeSellKeyword;

    @Schema(description = "店铺横幅url", example = "https://www.iocoder.cn")
    private String storeBannerUrl;

    @Schema(description = "连接打开方式 0新窗口 1 当前窗口", example = "2")
    private Boolean storeBannerOpenType;

    @Schema(description = "创建者姓名", example = "张三")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}