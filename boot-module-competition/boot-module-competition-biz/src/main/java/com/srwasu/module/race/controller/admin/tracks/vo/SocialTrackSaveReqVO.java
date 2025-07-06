package com.srwasu.module.race.controller.admin.tracks.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;


@Schema(description = " 竞赛管理后台 - 社会赛道队伍新增/修改 Request VO")
@Data
public class SocialTrackSaveReqVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;
    @Schema(description = "公司名称")
    private String companyName;
    @Schema(description = "项目名称")
    private String projectName;
    @Schema(description = "项目服务范围")
    private String serviceScope;
    @Schema(description = "报名表链接")
    private String projectLeader;
    @Schema(description = "项目负责人")
    private String phone;
    @Schema(description = "报名表链接")
    private String registrationFormUrl;
    @Schema(description = "证书链接")
    private String certificateUrl;
    @Schema(description = "审核状态", example = "0, 1, 2")
    private Integer status;
}