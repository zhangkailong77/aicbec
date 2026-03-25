package com.srwasu.module.race.controller.admin.counts.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 参赛选手练习时间新增/修改 Request VO")
@Data
public class CountsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15098")
    private Integer id;

    @Schema(description = "用户", example = "25374")
    private String acount;

}