package com.srwasu.module.b2b.controller.admin.optional.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "管理后台 - b2b-关键字新增/修改 Request VO")
@Data
public class OptionalSaveReqVO {

    @Schema(description = "id", example = "11140")
    private Integer id;

    @Schema(description = "倾向")
    private Integer inclination;

    @Schema(description = "倾向建议")
    private Integer inclinationProposal;

    @Schema(description = "潜在数量")
    private String potentialQuantity;

    @Schema(description = "推荐原因", example = "32653")
    private Integer promoteId;

    @Schema(description = "推荐原因")
    private String recommendationReasons;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "是否选择")
    private Integer isSelect;

    @Schema(description = "类型", example = "1")
    private Integer type;

    @Schema(description = "区间")
    private String section;

}