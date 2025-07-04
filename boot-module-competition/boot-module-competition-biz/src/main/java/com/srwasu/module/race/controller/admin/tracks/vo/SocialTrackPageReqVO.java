package com.srwasu.module.race.controller.admin.tracks.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 竞赛单元团队分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SocialTrackPageReqVO extends PageParam {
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