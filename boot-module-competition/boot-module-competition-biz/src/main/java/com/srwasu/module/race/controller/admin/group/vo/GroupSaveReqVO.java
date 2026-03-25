package com.srwasu.module.race.controller.admin.group.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 赛程分组新增/修改 Request VO")
@Data
public class GroupSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26439")
    private Integer id;

    @Schema(description = "赛程id", example = "22529")
    private Integer sId;

    @Schema(description = "评委ids")
    private String jIds;

    @Schema(description = "团队ids")
    private String tIds;

}