package com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-买家信息新增/修改 Request VO")
@Data
public class BuyerInfoSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12756")
    private Long id;

    @Schema(description = "英文名", example = "芋艿")
    private String engName;

    @Schema(description = "中文名", example = "芋艿")
    private String cnhName;

    @Schema(description = "所在国家")
    private String country;

    @Schema(description = "所在城市")
    private String city;

    @Schema(description = "收获地址")
    private String address;

    @Schema(description = "联系电话")
    private String telephone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "创建者名称", example = "芋艿")
    private String createName;

}