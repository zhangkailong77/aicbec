package com.srwasu.module.race.controller.admin.teachers.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 指导老师表	分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeachersPageReqVO extends PageParam {

    @Schema(description = "指导老师姓名", example = "芋艿")
    private String name;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "职务")
    private String job;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "团队id", example = "6395")
    private Integer teamId;

}