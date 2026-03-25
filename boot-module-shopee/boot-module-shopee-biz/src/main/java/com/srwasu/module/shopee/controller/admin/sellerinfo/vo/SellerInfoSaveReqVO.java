package com.srwasu.module.shopee.controller.admin.sellerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;

import java.util.*;

@Schema(description = "管理后台 - shopee注册信息新增/修改 Request VO")
@Data
public class SellerInfoSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16840")
    private Long id;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "28932")
    private Long uid;
    @Schema(description = "队伍id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28932")
    private Long teamId;

    @Schema(description = "卖家类型0:个人 1：企业", example = "1")
    private Integer sellerType;

    @Schema(description = "全名", example = "李四")
    private String fullName;

    @Schema(description = "身份证号/护照号")
    private String cardNumber;

    @Schema(description = "公司名称", example = "赵六")
    private String companyName;

    @Schema(description = "企业注册号")
    private String registration;

    @Schema(description = "店铺名称", example = "张三")
    private String shopName;

    @Schema(description = "收货地址")
    private String pickupAddress;

    @Schema(description = "电子邮箱")
    private String email;

    @Schema(description = "运输渠道")
    private String shippingChannel;

    private String phoneNumber;

}