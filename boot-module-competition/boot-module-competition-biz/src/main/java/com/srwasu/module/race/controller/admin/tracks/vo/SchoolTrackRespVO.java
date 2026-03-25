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
    @Schema(description = "学校名称", example = "xx学校")
    private String schoolName;
    @Schema(description = "团队名称", example = "xxx队")
    private String teamName;
    @Schema(description = "队长姓名", example = "张三")
    private String leaderName;
    @Schema(description = "队长国家", example = "CN")
    private String leaderCountry;
    @Schema(description = "队长手机号码", example = "13888888888")
    private String leaderPhone;
    @Schema(description = "队长邮箱", example = "xx@xx.com")
    private String leaderEmail;
    @Schema(description = "队员1姓名", example = "张三")
    private String memberName1;
    @Schema(description = "队员1国家", example = "CN")
    private String memberCountry1;
    @Schema(description = "队员1学校", example = "xx学校")
    private String memberSchool1;
    @Schema(description = "队员2姓名", example = "张三")
    private String memberName2;
    @Schema(description = "队员2国家", example = "CN")
    private String memberCountry2;
    @Schema(description = "队员2学校", example = "xx学校")
    private String memberSchool2;
    @Schema(description = "队员3姓名", example = "张三")
    private String memberName3;
    @Schema(description = "队员3国家", example = "CN")
    private String memberCountry3;
    @Schema(description = "队员3学校", example = "xx学校")
    private String memberSchool3;
    @Schema(description = "队员4姓名", example = "张三")
    private String memberName4;
    @Schema(description = "队员4国家", example = "CN")
    private String memberCountry4;
    @Schema(description = "队员4学校", example = "xx学校")
    private String memberSchool4;
    @Schema(description = "指导老师1姓名", example = "张三")
    private String teacherName1;
    @Schema(description = "指导老师1电话", example = "13888888888")
    private String teacherPhone1;
    @Schema(description = "指导老师1学院", example = "xx学院")
    private String teacherCollege1;
    @Schema(description = "指导老师1职务", example = "老师")
    private String teacherOffice1;
    @Schema(description = "指导老师2姓名", example = "张三")
    private String teacherName2;
    @Schema(description = "指导老师2电话", example = "13888888888")
    private String teacherPhone2;
    @Schema(description = "指导老师2学院", example = "xx学院")
    private String teacherCollege2;
    @Schema(description = "指导老师2职务", example = "老师")
    private String teacherOffice2;
    @Schema(description = "证明材料链接", example = "xxxxx")
    private String certificateUrl;
    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0未审核, 1通过, 2拒绝")
    private Integer status;
}
