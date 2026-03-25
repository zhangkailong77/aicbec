package com.srwasu.module.race.controller.admin.teams.vo;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 竞赛单元团队分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamsPageReqVO extends PageParam {

    @Schema(description = "团队名字", example = "张三")
    private String name;

    @Schema(description = "学校名称")
    private String school;

    @Schema(description = "所属省份")
    private String province;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "指导老师们")
    private List<TeachersDO> teachers;
    @Schema(description = "学历")
    private String degree;
    @Schema(description = "参赛队员们")
    private List<TeamMenbersDO> teamMenbers;

}