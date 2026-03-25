package com.srwasu.module.ozon.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/05
 **/


@Schema(description = "Ozon管理后台 - Ozon仓库地址")
@Data
public class OzonAddressVO {

    @Schema(description = "国家")
    private String country;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "街道")
    private String street;

    @Schema(description = "邮政编码")
    private String zipcode;

    @Schema(description = "楼层")
    private String floor;

    @Schema(description = "建筑")
    private String building;

    @Schema(description = "公寓号")
    private String apartment;

}

