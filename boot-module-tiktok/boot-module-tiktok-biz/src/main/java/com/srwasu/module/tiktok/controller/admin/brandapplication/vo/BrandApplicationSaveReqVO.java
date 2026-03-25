package com.srwasu.module.tiktok.controller.admin.brandapplication.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok品牌授权申请新增/修改 Request VO")
@Data
public class BrandApplicationSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15423")
    private Integer id;

    @Schema(description = "授权类型，0是商标所有人 1是一级 2是二级 3是三级 4全国独一级", example = "1")
    private Integer type;

    @Schema(description = "商标拥有者")
    private String owner;

    @Schema(description = "商标名称", example = "张三")
    private String trademarkName;

    @Schema(description = "注册号码")
    private String registrationNumber;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "品牌名称", example = "赵六")
    private String brandName;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "商标注册申请日期")
    private LocalDateTime trademarkStartTime;

    @Schema(description = "商标结束日期")
    private LocalDateTime trademarkEndTime;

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

}