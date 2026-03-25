package com.srwasu.module.race.controller.admin.platformscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 平台操作得分新增/修改 Request VO")
@Data
public class PlatformScoreSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7612")
    private Integer id;

    @Schema(description = "平台类型，0是亚马逊,1是速卖通,2是B2B国际站", example = "1")
    private Integer type;

    @Schema(description = "团队id", example = "29902")
    private Integer teamId;

    @Schema(description = "分数")
    private Long grade;
    @Schema(description = "赛程id")
    private Integer scheduleId;

    @Schema(description = "提交状态")
    private Integer status;

}