package com.srwasu.module.shopee.controller.admin.freight.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - shopee-快递分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FreightPageReqVO extends PageParam {

    @Schema(description = "s_id", example = "22707")
    private Long sId;

    @Schema(description = "运费促销名称", example = "张三")
    private String name;

    @Schema(description = "0没有限时1所选的促销期间")
    private Integer during;

    @Schema(description = "这块预算")
    private Integer discountBudget;

    @Schema(description = "渠道")
    private String chanel;

    @Schema(description = "运费json数组")
    private String value;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "折扣预算开始时间")
    private String beginTime;

    @Schema(description = "折扣预算结束时间")
    private String endTime;

    @Schema(description = "折扣预算value")
    private String discountValue;

    private String status;

}