package com.srwasu.module.race.controller.admin.schedules.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 赛程 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SchedulesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8532")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "赛事名称", example = "芋艿")
    @ExcelProperty("赛事名称")
    private String name;

    @Schema(description = "赛事类型，0是全国预选赛，1是总决赛", example = "2")
    @ExcelProperty("赛事类型，0是全国预选赛，1是总决赛")
    private Integer type;
    @Schema(description = "省份", example = "陕西省")
    private String province;
    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @Schema(description = "评审开始时间")
    @ExcelProperty("评审开始时间")
    private LocalDateTime pstartTime;

    @Schema(description = "评审结束时间")
    @ExcelProperty("评审结束时间")
    private LocalDateTime pendTime;
    @Schema(description = "分组数量")
    private Integer groupCount;
    @Schema(description = "团队ids, 使用,隔开")
    @ExcelProperty("团队ids, 使用,隔开")
    private String teamIds;

    @Schema(description = "评委ids , 使用,隔开")
    @ExcelProperty("评委ids , 使用,隔开")
    private String juryIds;

    @Schema(description = "评委juryNames, 使用,隔开")
    @ExcelProperty("评委juryNames , 使用,隔开")
    private String juryNames;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}