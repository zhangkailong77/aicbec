package com.srwasu.module.shopee.controller.admin.freight.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - shopee-快递新增/修改 Request VO")
@Data
public class FreightSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31705")
    private Long id;

    @Schema(description = "s_id", example = "22707")
    private Long sId;

    @Schema(description = "运费促销名称", example = "张三")
    private String name;

    @Schema(description = "0没有限时1所选的促销期间")
    private Integer during;

    @Schema(description = "这块预算")
    private Integer discountBudget;

    @Schema(description = "渠道")
    private String chanel;

    @Schema(description = "运费json数组")
    private String value;

    @Schema(description = "折扣预算开始时间")
    private String beginTime;

    @Schema(description = "折扣预算结束时间")
    private String endTime;

    @Schema(description = "折扣预算value")
    private String discountValue;

}