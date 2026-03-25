package com.srwasu.module.race.controller.admin.teachers.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
 

@Schema(description = " 竞赛管理后台 - 指导老师表	新增/修改 Request VO")
@Data
public class TeachersSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22713")
    private Integer id;

    @Schema(description = "指导老师姓名", example = "芋艿")
    private String name;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "职务")
    private String job;

    @Schema(description = "团队id", example = "6395")
    private Integer teamId;

}