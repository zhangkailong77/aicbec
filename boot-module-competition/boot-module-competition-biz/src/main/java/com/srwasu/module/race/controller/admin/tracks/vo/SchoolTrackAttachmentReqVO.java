package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@Schema(description = "竞赛管理后台 - 院校赛道附件上传 Request VO")
public class SchoolTrackAttachmentReqVO {

    @NotBlank(message = "队长手机号不能为空")
    @Schema(description = "队长手机号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13800000000")
    private String leaderPhone;

    @Schema(description = "团队形象照链接")
    private String teamPhotoUrl;

    @Schema(description = "团队承诺书链接")
    private String teamCommitmentUrl;
}
