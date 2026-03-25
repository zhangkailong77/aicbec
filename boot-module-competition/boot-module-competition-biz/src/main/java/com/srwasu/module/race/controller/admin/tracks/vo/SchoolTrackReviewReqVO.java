package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Schema(description = " 竞赛管理后台 - 院校赛道队伍审核 Request VO")
@Data
public class SchoolTrackReviewReqVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}