package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author yxs
 * @description 院校通道报名信息
 * @create 2025/7/4 10:07
 */
@Data
@Schema(description = " 竞赛管理后台 - 院校赛道队伍 Response VO")
public class SocialTrackRespVO {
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
