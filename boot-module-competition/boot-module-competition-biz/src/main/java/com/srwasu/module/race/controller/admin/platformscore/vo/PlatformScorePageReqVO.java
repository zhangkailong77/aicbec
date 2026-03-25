package com.srwasu.module.race.controller.admin.platformscore.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 平台操作得分分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PlatformScorePageReqVO extends PageParam {

    @Schema(description = "平台类型，0是亚马逊,1是速卖通,2是B2B国际站", example = "1")
    private Integer type;

    @Schema(description = "团队id", example = "29902")
    private Integer teamId;

    @Schema(description = "分数")
    private Long grade;
    @Schema(description = "赛程id")
    private Integer scheduleId;

}