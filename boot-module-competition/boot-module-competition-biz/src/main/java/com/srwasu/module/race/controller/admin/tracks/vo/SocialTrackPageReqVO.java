package com.srwasu.module.race.controller.admin.tracks.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 社会赛道队伍分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SocialTrackPageReqVO extends PageParam {
    @Schema(description = "公司名称", example = "xx公司")
    private String companyName;
    @Schema(description = "项目名称", example = "xx项目")
    private String projectName;
    @Schema(description = "项目负责人", example = "xx负责人")
    private String projectLeader;
    @Schema(description = "国家", example = "CN")
    private String country;
    @Schema(description = "手机号码", example = "13888888888")
    private String phone;
    @Schema(description = "邮箱", example = "xx@xx.com")
    private String email;
    @Schema(description = "审核状态", example = "0未审核, 1通过, 2拒绝")
    private Integer status;
    @Schema(description = "开始时间", example = "2022-01-01 00:00:00", pattern = "yyyy-MM-dd HH:mm:ss")
    // @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @Schema(description = "结束时间", example = "2022-01-01 00:00:00", pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;
}