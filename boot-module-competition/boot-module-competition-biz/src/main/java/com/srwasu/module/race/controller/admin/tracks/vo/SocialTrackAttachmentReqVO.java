package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@Schema(description = "竞赛管理后台 - 社会赛道附件上传 Request VO")
public class SocialTrackAttachmentReqVO {

    @NotBlank(message = "手机号不能为空")
    @Schema(description = "报名手机号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13800000000")
    private String phone;

    @Schema(description = "团队承诺书链接")
    private String teamCommitmentUrl;
}
