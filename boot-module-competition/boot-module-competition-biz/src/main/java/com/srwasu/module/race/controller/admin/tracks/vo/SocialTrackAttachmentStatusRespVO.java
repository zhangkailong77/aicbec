package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "竞赛管理后台 - 社会赛道附件状态 Response VO")
public class SocialTrackAttachmentStatusRespVO {

    @Schema(description = "团队承诺书链接")
    private String teamCommitmentUrl;
}
