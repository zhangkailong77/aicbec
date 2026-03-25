package com.srwasu.module.race.controller.admin.teammenbers.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;



import java.util.List;



@Schema(description = " 竞赛管理后台 - 参赛队员团队response")
@Data
@ExcelIgnoreUnannotated
public class TeamAndTeacherMenbersResVO  {

    @Schema(description = "参赛队员信息")
    //参赛队员信息
    private List<TeamMenbersDO> teamMenbers;

    @Schema(description = "参赛团队信息")
    //参赛队员信息
    private TeamsDO teamsDO;

    @Schema(description = "指导老师")
    //指导老师
    private List<TeachersDO> teachers;

    @Schema(description = "竞赛信息")
    //竞赛信息
    private SchedulesDO schedules;

    @Schema(description = "评委信息")
    //评委信息
    private List<JuryDO> juryInfos;


}