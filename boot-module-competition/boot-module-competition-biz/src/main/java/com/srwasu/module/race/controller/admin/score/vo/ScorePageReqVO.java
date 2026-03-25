package com.srwasu.module.race.controller.admin.score.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 竞赛成绩分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScorePageReqVO extends PageParam {

    @Schema(description = "团队id", example = "25883")
    private Long teamId;

    @Schema(description = "选品方案得分")
    private Integer score;

    @Schema(description = "平台操作得分")
    private Integer mediaScore;

    @Schema(description = "总成绩")
    private Integer totalScore;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "userId")
    private Long userId;
}