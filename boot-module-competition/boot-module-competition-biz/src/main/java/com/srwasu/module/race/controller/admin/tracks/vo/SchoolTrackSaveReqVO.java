package com.srwasu.module.race.controller.admin.tracks.vo;

import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


@Schema(description = " 竞赛管理后台 - 院校赛道队伍新增/修改 Request VO")
@Data
public class SchoolTrackSaveReqVO {
    @Schema(description = "id")
    private Long id;
    @Schema(description = "学校名称")
    private String schoolName;
    @Schema(description = "学校负责人")
    private String schoolLeaderName;
    @Schema(description = "学校负责人职务")
    private String schoolLeaderOffice;
    @Schema(description = "国家", example = "CN")
    private String country;
    @Schema(description = "学校负责人手机号")
    private String phone;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "报名表链接")
    private String registrationFormUrl;
    @Schema(description = "证书链接")
    private String certificateUrl;
    @Schema(description = "审核状态", example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}