package com.srwasu.module.race.controller.admin.score.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - 竞赛成绩新增/修改 Request VO")
@Data
public class ScoreSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2926")
    private Long id;

    @Schema(description = "团队id", example = "25883")
    private Long teamId;

    @Schema(description = "选品方案得分")
    private Integer score;

    @Schema(description = "平台操作得分")
    private Integer mediaScore;

    @Schema(description = "总成绩")
    private Integer totalScore;

    /**
     * 竞赛id
     */
    private Integer scheduleId;

}