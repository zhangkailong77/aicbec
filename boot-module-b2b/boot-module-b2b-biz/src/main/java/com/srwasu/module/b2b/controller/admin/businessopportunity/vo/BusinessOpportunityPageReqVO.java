package com.srwasu.module.b2b.controller.admin.businessopportunity.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-rfq商机信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BusinessOpportunityPageReqVO extends PageParam {

    @Schema(description = "公司ID", example = "16741")
    private Integer comid;

    @Schema(description = "产品名称", example = "王五")
    private String productName;

    @Schema(description = "产品详细信息的JSON格式")
    private String content;

    @Schema(description = "总报价座位数")
    private Integer quotationSeat;

    @Schema(description = " 剩余报价座位数")
    private Integer surplusQuotationSeat;

    @Schema(description = "类别ID")
    private String categoryIds;

    @Schema(description = "类别名称")
    private String categoryNames;

    @Schema(description = "采购类型", example = "1")
    private String purchaseType;

    @Schema(description = "其他采购类型")
    private String purchaseTypeOrther;

    @Schema(description = "定制类型")
    private String purchaseTypeCustomized;

    @Schema(description = "其他定制类型")
    private String purchaseTypeCustomizedOrther;

    @Schema(description = "采购目标")
    private String purchaseObjective;

    @Schema(description = "其他采购目标")
    private String purchaseObjectiveOrther;

    @Schema(description = "数量")
    private Integer num;

    @Schema(description = "件数")
    private String pieces;

    @Schema(description = "贸易条款")
    private String tradeTerms;

    @Schema(description = "最大预算")
    private BigDecimal maxBudget;

    @Schema(description = "价格类型", example = "2")
    private String priceType;

    @Schema(description = "产品详细信息")
    private String details;

    @Schema(description = "文件附件")
    private String files;

    @Schema(description = "额外文件附件")
    private String filesTwo;

    @Schema(description = "邮件")
    private String mail;

    @Schema(description = "目的地国家ID", example = "17932")
    private Integer destinationCountryId;

    @Schema(description = "目的地国家")
    private String destinationCountry;

    @Schema(description = "目的地国家图片URL")
    private String destinationCountryImg;

    @Schema(description = "交付天数")
    private Integer deliveryDay;

    @Schema(description = "状态", example = "2")
    private Integer status;

    @Schema(description = "完整性")
    private Integer integrity;

    @Schema(description = "支付类型", example = "2")
    private String payType;

    @Schema(description = "白名单号")
    private String whiteNo;

    @Schema(description = "公司名称", example = "李四")
    private String companyName;

    @Schema(description = "电子邮件")
    private String email;

    @Schema(description = "公司电话")
    private String companyTel;

    @Schema(description = "负责人")
    private String personCharge;

    @Schema(description = "个人图片")
    private String personImg;

    @Schema(description = "签名")
    private Integer sign;

    @Schema(description = "存在状态")
    private Integer isExist;

    @Schema(description = "创建时间戳")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "过期时间戳")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] overTime;

    @Schema(description = "个人姓名", example = "赵六")
    private String personalName;

    @Schema(description = "头像图片URL")
    private String avatar;

}