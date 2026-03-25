package com.srwasu.module.amazon.controller.admin.country.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

@Schema(description = "亚马逊管理后台 - 国家列新增/修改 Request VO")
@Data
public class CountrySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "307")
    private Integer id;

    @Schema(description = "国家名称", example = "芋艿")
    private String countryName;

    @Schema(description = "国家照片")
    private String countryImg;

}