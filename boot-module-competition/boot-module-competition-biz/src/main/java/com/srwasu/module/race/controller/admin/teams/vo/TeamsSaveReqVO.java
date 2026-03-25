package com.srwasu.module.race.controller.admin.teams.vo;

import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;


@Schema(description = " 竞赛管理后台 - 竞赛单元团队新增/修改 Request VO")
@Data
public class TeamsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1919")
    private Integer id;

    @Schema(description = "团队名字", example = "张三")
    private String name;

    @Schema(description = "学校名称")
    private String school;

    @Schema(description = "所属省份")
    private String province;


    @Schema(description = "指导老师们")
    private List<TeachersDO> teachers;
    @Schema(description = "参赛队员们")
    private List<TeamMenbersDO> teamMenbers;
    @Schema(description = "学历")
    private String degree;
}