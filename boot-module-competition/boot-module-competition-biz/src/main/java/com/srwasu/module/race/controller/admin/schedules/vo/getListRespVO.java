package com.srwasu.module.race.controller.admin.schedules.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = " 竞赛管理后台 - 查看团队分数列表 Response VO")
@Data
@ExcelIgnoreUnannotated
public class getListRespVO {

    @Schema(description = "团队id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8532")
    private Integer id;

    @Schema(description = "团队名称", example = "芋艿")
    private String name;

    @Schema(description = "平台平均分", example = "98.5")
    private BigDecimal count1;

    @Schema(description = "选品平均分", example = "98.5")
    private BigDecimal count2;
    @Schema(description = "分组数量")
    private Integer groupCount;
    @Schema(description = "最终得分平均分", example = "98.5")
    private BigDecimal count3;

}