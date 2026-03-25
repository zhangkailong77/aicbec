package com.srwasu.module.race.controller.admin.teams.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = " 竞赛管理后台 - 竞赛单元团队 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TeamsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1919")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "团队名字", example = "张三")
    @ExcelProperty("团队名字")
    private String name;

    @Schema(description = "学校名称")
    @ExcelProperty("学校名称")
    private String school;

    @Schema(description = "所属省份")
    @ExcelProperty("所属省份")
    private String province;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "学历")
    private String degree;
    @Schema(description = "指导老师们")
    private List<TeachersDO> teachers;
    @Schema(description = "参赛队员们")
    private List<TeamMenbersDO> teamMenbers;

}