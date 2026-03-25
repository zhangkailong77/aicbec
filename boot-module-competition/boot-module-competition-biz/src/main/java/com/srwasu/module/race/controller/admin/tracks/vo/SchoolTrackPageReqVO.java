package com.srwasu.module.race.controller.admin.tracks.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author yxs
 * @description 校园赛道分页请求VO
 * @create 2025/7/4 10:30
 */
@Schema(description = "竞赛管理后台 - 校园赛道队伍分页 Request VO")
@Data
public class SchoolTrackPageReqVO extends PageParam {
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
    @Schema(description = "审核状态",  example = "0未审核, 1通过, 2拒绝")
    private Integer status;
    @Schema(description = "开始时间", example = "2022-01-01 00:00:00")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @Schema(description = "结束时间", example = "2022-01-01 00:00:00")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
}