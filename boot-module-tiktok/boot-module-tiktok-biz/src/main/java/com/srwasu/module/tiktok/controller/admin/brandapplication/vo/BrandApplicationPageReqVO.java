package com.srwasu.module.tiktok.controller.admin.brandapplication.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - tiktok品牌授权申请分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BrandApplicationPageReqVO extends PageParam {

    @Schema(description = "授权类型，0是商标所有人 1是一级 2是二级 3是三级 4全国独一级", example = "1")
    private Integer type;

    @Schema(description = "商标拥有者")
    private String owner;

    @Schema(description = "商标名称", example = "张三")
    private String trademarkName;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "注册号码")
    private String registrationNumber;

    @Schema(description = "品牌名称", example = "赵六")
    private String brandName;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "商标注册申请日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] trademarkStartTime;

    @Schema(description = "商标结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] trademarkEndTime;

    @Schema(description = "申请商品类别")
    private String category;

    @Schema(description = "商标证书url 可用,隔开")
    private String trademarkCertificate;

    @Schema(description = "电子邮箱")
    private String email;

    @Schema(description = "到期日 用于123级别和全国独一级")
    private LocalDateTime expiryDate1;

    @Schema(description = "授权url 可用,隔开")
    private String authorization1;

    @Schema(description = "到期日 用于123级别和全国独一级")
    private LocalDateTime expiryDate2;

    @Schema(description = "授权url 可用,隔开")
    private String authorization2;

    @Schema(description = "到期日 用于123级别和全国独一级")
    private LocalDateTime expiryDate3;

    @Schema(description = "授权url 可用,隔开")
    private String authorization3;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}