package com.srwasu.module.b2b.controller.admin.companyfactory.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公司合作厂家分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyFactoryPageReqVO extends PageParam {

    @Schema(description = "companyId", example = "1319")
    private Long comid;

    @Schema(description = "工厂名", example = "李四")
    private String factoryName;

    @Schema(description = "合同")
    private String contract;

    @Schema(description = "合作年限")
    private Integer cooperationYears;

    @Schema(description = "上年合作金额")
    private String cooperationAmount;

    @Schema(description = "合作工厂供应详细")
    private String detail;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}