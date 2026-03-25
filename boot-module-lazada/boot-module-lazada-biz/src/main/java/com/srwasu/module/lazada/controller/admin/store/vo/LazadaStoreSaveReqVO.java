package com.srwasu.module.lazada.controller.admin.store.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - lazada-店铺新增/修改 Request VO")
@Data
public class LazadaStoreSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28583")
    private Long id;

    @Schema(description = "卖家id", example = "4270")
    private Long sId;

    @Schema(description = "	商店名称", example = "李四")
    private String storeName;

    @Schema(description = "logo")
    private String logo;

    @Schema(description = "商店介绍", example = "你猜")
    private String description;

    @Schema(description = "卖家类型0个人1商家", example = "2")
    private Integer type;

    @Schema(description = "店铺名称", example = "芋艿")
    private String name;

    @Schema(description = "身份证号码/护照号码")
    private String card;

    @Schema(description = "店铺英文名称")
    private String nameEnglish;

    @Schema(description = "店铺连接")
    private String stroeLink;

    @Schema(description = "店铺粉丝券显示模式")
    private String showModel;

    @Schema(description = "banner图")
    private String banner;

}