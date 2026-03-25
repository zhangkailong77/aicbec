package com.srwasu.module.amazon.controller.admin.warehouses.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "亚马逊管理后台 - 亚马逊仓库新增/修改 Request VO")
@Data
public class WarehousesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Integer id;

    @Schema(description = "仓库名称", example = "芋艿")
    private String name;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "省")
    private String province;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "全名地址")
    private String fullAddress;

}
