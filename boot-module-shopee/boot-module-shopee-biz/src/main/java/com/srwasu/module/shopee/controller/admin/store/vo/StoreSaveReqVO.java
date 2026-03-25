package com.srwasu.module.shopee.controller.admin.store.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - shopee-店铺新增/修改 Request VO")
@Data
public class StoreSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31511")
    private Long id;

    @Schema(description = "卖家id", example = "11025")
    private Long sId;

    @Schema(description = "	商店名称", example = "赵六")
    private String storeName;

    @Schema(description = "logo")
    private String logo;

    @Schema(description = "商店介绍", example = "你说的对")
    private String description;

    @Schema(description = "卖家类型0个人1商家", example = "1")
    private Integer type;

    @Schema(description = "姓名", example = "赵六")
    private String name;

    @Schema(description = "身份证号码/护照号码")
    private String card;

}