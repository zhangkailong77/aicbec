package com.srwasu.module.amazon.controller.admin.keywords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;

import java.util.*;

@Schema(description = "亚马逊管理后台 - 关键词新增/修改 Request VO")
@Data
public class KeywordsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18821")
    private Integer id;

    @Schema(description = "类型，0否定类型", example = "1")
    private Integer type;

    @Schema(description = "关键字名称")
    private String keyword;

    @Schema(description = "广告id", example = "23570")
    private Integer refAdvertiseId;

}
