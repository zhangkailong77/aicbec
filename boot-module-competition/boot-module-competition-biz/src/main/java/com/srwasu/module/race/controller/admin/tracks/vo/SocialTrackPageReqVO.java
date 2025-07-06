package com.srwasu.module.race.controller.admin.tracks.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 社会赛道队伍分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SocialTrackPageReqVO extends PageParam {
    @Schema(description = "公司名称", example = "xx公司")
    private String companyName;
    @Schema(description = "项目名称", example = "xx项目")
    private String projectName;
    @Schema(description = "项目服务范围", example = "xx服务范围")
    private String serviceScope;
    @Schema(description = "项目负责人", example = "xx负责人")
    private String projectLeader;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0, 1, 2")
    private Integer status;
}