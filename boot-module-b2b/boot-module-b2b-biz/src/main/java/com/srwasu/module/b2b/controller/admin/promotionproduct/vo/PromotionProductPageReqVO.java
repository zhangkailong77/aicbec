package com.srwasu.module.b2b.controller.admin.promotionproduct.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - b2b-外贸直通车-产品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionProductPageReqVO extends PageParam {

    @Schema(description = "外贸直通车id", example = "20102")
    private Long promotionId;

    @Schema(description = "产品id", example = "13274")
    private Long productId;

    @Schema(description = "开始时间", example = "13274")
    private String beginTime;

    @Schema(description = "结束时间", example = "13274")
    private String endTime;

}