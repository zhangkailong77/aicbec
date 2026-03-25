package com.srwasu.module.race.controller.admin.schedules.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = " 竞赛管理后台 - 评分进度 Response VO")
@Data
@ExcelIgnoreUnannotated
public class getGradingProgressListVO {

    @Schema(description = "评委名称", example = "芋艿")
    private String nickname;

    @Schema(description = "评分进度百分比", example = "98.5")
    private BigDecimal present;

    @Schema(description = "分组数量")
    private Integer groupCount;
}