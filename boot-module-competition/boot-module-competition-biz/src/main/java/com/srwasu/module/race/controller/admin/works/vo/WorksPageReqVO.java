package com.srwasu.module.race.controller.admin.works.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = " 竞赛管理后台 - 作品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WorksPageReqVO extends PageParam {

    @Schema(description = "赛事id", example = "30603")
    private Integer scheduleId;

    @Schema(description = "作品名", example = "芋艿")
    private String name;

    @Schema(description = "作品地址", example = "https://www.iocoder.cn")
    private String url;
    @Schema(description = "类型", example = "0是文字类型，1是视频")
    private Integer type;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "teamId", requiredMode = Schema.RequiredMode.REQUIRED, example = "21588")
    private Integer teamId;

}