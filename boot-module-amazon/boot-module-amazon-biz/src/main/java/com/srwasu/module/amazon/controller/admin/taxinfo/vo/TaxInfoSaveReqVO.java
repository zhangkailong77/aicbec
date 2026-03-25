package com.srwasu.module.amazon.controller.admin.taxinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 税务信息新增/修改 Request VO")
@Data
public class TaxInfoSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19195")
    private Integer id;

    @Schema(description = "是否拥有RFC，1拥有")
    private Integer isRfc;

    @Schema(description = "RFC编号")
    private String rfcCode;

    @Schema(description = "用于目的", example = "李四")
    private String legalName;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "省")
    private String province;

    @Schema(description = "城市")
    private String city;
    @Schema(description = "卖家id")
    private Integer sellerId;
    @Schema(description = "地址")
    private String address;

    @Schema(description = "地址2")
    private String address2;

    @Schema(description = "邮编")
    private String postcode;

}
