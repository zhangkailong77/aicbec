package com.srwasu.module.tiktok.controller.admin.warehouses.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - tiktok仓库新增/修改 Request VO")
@Data
public class WarehousesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27790")
    private Integer id;

    @Schema(description = "仓库类型，0是提货 1是退货", example = "1")
    private Integer type;

    @Schema(description = "仓库名称", example = "张三")
    private String wName;

    @Schema(description = "仓库代码")
    private String wCode;

    @Schema(description = "联系人", example = "李四")
    private String name;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "仓库地址详细")
    private String address1;

    @Schema(description = "国家省市邮编")
    private String address2;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "状态", example = "2")
    private Integer status;
}