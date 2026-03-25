package com.srwasu.module.race.controller.admin.teams.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = " 竞赛管理后台 - 竞赛首页 Response VO")
@Data
public class TeamsIndexVO {

    @Schema(description = "所属省份")
    private String province;

    @Schema(description = "团队数量")
    private Integer count;

}