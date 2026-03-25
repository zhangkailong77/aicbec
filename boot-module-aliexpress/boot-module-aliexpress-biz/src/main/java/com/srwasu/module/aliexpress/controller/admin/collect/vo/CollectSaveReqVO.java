package com.srwasu.module.aliexpress.controller.admin.collect.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-我的收藏新增/修改 Request VO")
@Data
public class CollectSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "29545")
    private Long id;

    @Schema(description = "店铺主键", example = "27091")
    private Long shopId;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

}