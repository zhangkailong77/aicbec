package com.srwasu.module.race.controller.admin.schedules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 赛程新增/修改 Request VO")
@Data
public class SchedulesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8532")
    private Integer id;

    @Schema(description = "赛事名称", example = "芋艿")
    private String name;

    @Schema(description = "赛事类型，0是全国预选赛，1是总决赛，2是社会赛道，3是院校赛道", example = "4")
    private Integer type;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
    @Schema(description = "省份", example = "陕西省")
    private String province;
    @Schema(description = "评审开始时间")
    private LocalDateTime pstartTime;

    @Schema(description = "评审结束时间")
    private LocalDateTime pendTime;

    @Schema(description = "团队ids, 使用,隔开")
    private String teamIds;

    @Schema(description = "评委ids , 使用,隔开")
    private String juryIds;
    @Schema(description = "分组数量")
    private Integer groupCount;

}