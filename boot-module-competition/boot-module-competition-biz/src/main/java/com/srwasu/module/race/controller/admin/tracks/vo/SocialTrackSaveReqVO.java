package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;


@Schema(description = " 竞赛管理后台 - 竞赛单元团队新增/修改 Request VO")
@Data
public class SocialTrackSaveReqVO {

    private Long id;
    private String companyName;
    private String projectName;
    private String serviceScope;
    private String projectLeader;
    private String phone;
    private String registrationFormUrl;
    private String certificateUrl;
    private LocalDateTime updateTime;
    private Integer status;
}