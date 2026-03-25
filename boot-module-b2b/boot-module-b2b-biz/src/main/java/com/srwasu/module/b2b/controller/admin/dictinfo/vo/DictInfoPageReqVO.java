package com.srwasu.module.b2b.controller.admin.dictinfo.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b -字典值分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DictInfoPageReqVO extends PageParam {

    @Schema(description = "name", example = "芋艿")
    private String name;

    @Schema(description = "英文名称", example = "芋艿")
    private String englishName;

    @Schema(description = "类型", example = "1")
    private Integer type;

    @Schema(description = "添加时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime addTime;

}