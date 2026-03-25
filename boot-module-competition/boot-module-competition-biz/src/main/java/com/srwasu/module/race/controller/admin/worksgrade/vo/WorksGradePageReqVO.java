package com.srwasu.module.race.controller.admin.worksgrade.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 作品评分表	分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WorksGradePageReqVO extends PageParam {

    @Schema(description = "作品id", example = "28292")
    private Integer workId;

    @Schema(description = "作品名", example = "王五")
    private String name;

    @Schema(description = "团队id，团队编号", example = "31430")
    private Integer teamId;

    @Schema(description = "团队名", example = "赵六")
    private String teamName;

    @Schema(description = "作品类型，0是文字类型，1是视频类型", example = "2")
    private Integer type;

    @Schema(description = "分数")
    private BigDecimal grade;

    @Schema(description = "评委id", example = "27066")
    private Integer juryId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "竞赛id", example = "27066")
    private Integer scheduleId;

}