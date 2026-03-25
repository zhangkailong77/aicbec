package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author yxs
 * @description 院校通道报名信息
 * @create 2025/7/4 10:07
 */
@Data
@Schema(description = " 竞赛管理后台 - 社会赛道队伍审核 Response VO")
public class SocialTrackReviewReqVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}
