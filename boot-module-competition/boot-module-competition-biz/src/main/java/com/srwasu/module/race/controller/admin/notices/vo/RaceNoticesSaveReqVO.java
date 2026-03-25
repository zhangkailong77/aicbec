package com.srwasu.module.race.controller.admin.notices.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Schema(description = " 竞赛管理后台 - 通知公告新增/修改 Request VO")
@Data
public class RaceNoticesSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21427")
    private Integer id;

    @Schema(description = "标题名", example = "李四")
    private String name;

    @Schema(description = "内容")
    private String content;
    @Schema(description = "图片")
    private String imgs;

}