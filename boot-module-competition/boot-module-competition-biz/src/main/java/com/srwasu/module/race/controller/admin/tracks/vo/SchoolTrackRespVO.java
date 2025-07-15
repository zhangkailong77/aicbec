package com.srwasu.module.race.controller.admin.tracks.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author yxs
 * @description 院校通道报名信息
 * @create 2025/7/4 10:07
 */
@Data
@Schema(description = " 竞赛管理后台 - 院校赛道队伍 Response VO")
public class SchoolTrackRespVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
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
    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}
