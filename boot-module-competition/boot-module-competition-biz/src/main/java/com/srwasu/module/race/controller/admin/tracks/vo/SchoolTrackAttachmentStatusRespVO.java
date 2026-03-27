package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "竞赛管理后台 - 院校赛道附件状态 Response VO")
public class SchoolTrackAttachmentStatusRespVO {

    @Schema(description = "团队形象照链接")
    private String teamPhotoUrl;

    @Schema(description = "团队承诺书链接")
    private String teamCommitmentUrl;
}
