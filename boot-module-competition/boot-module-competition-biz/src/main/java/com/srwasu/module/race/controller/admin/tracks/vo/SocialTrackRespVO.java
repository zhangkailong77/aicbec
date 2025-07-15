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
@Schema(description = " 竞赛管理后台 - 社会赛道队伍 Response VO")
public class SocialTrackRespVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;
    @Schema(description = "公司名称")
    private String companyName;
    @Schema(description = "项目名称")
    private String projectName;
    @Schema(description = "项目负责人")
    private String projectLeader;
    @Schema(description = "国家", example = "CN")
    private String country;
    @Schema(description = "电话")
    private String phone;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "报名表链接")
    private String registrationFormUrl;
    @Schema(description = "证书链接")
    private String certificateUrl;
    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private LocalDateTime updateTime;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}
