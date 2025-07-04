package com.srwasu.module.race.controller.admin.tracks.vo;

import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


@Schema(description = " 竞赛管理后台 - 竞赛单元团队新增/修改 Request VO")
@Data
public class SchoolTrackSaveReqVO {

    private Long id;
    private String schoolName;
    private String schoolLeaderName;
    private String schoolLeaderOffice;
    private String phone;
    private String registrationFormUrl;
    private String certificateUrl;
    private LocalDateTime updateTime;
    private Integer status;
}