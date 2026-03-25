package com.srwasu.module.race.controller.admin.banners.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = " 竞赛管理后台 - banner表	新增/修改 Request VO")
@Data
public class BannersSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23659")
    private Integer id;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String url;

}