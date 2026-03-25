package com.srwasu.module.shopee.controller.admin.address.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - shioee发货地址新增/修改 Request VO")
@Data
public class AddressSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6305")
    private Long id;

    @Schema(description = "卖家id", example = "9084")
    private Long sId;

    @Schema(description = "名字", example = "张三")
    private String name;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "预设地址0否1是")
    private Integer flag1;

    @Schema(description = "取货地址0否1是")
    private Integer flag2;

    @Schema(description = "退货地址0否1是")
    private Integer flag3;

    private String area;

    private String postalCode;

}