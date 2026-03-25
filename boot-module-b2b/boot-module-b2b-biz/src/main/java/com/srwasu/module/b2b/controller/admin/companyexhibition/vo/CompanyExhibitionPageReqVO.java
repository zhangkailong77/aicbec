package com.srwasu.module.b2b.controller.admin.companyexhibition.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公司展会分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyExhibitionPageReqVO extends PageParam {

    @Schema(description = "companyId", example = "25688")
    private Long comid;

    @Schema(description = "展会名称", example = "王五")
    private String exhibitionName;

    @Schema(description = "参展年份")
    private Integer exhibitionYear;

    @Schema(description = "展会月份")
    private Integer exhibitionMonth;

    @Schema(description = "展会国家")
    private String exhibitionCountry;

    @Schema(description = "展会详情")
    private String exhibitionContent;

    @Schema(description = "参展照片")
    private String exhibitionImg;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}