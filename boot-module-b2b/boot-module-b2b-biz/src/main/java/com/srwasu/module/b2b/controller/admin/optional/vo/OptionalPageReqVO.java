package com.srwasu.module.b2b.controller.admin.optional.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - b2b-关键字分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OptionalPageReqVO extends PageParam {

    @Schema(description = "倾向")
    private String id;

    @Schema(description = "倾向")
    private Integer inclination;

    @Schema(description = "倾向建议")
    private Integer inclinationProposal;

    @Schema(description = "潜在数量")
    private String potentialQuantity;

    @Schema(description = "推荐原因", example = "32653")
    private Integer promoteId;

    @Schema(description = "推荐原因")
    private String recommendationReasons;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "是否选择")
    private Integer isSelect;

    @Schema(description = "类型", example = "1")
    private Integer type;

    @Schema(description = "区间")
    private String section;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}