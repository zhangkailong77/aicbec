package com.srwasu.module.race.controller.admin.counts.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 参赛选手练习时间 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CountsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15098")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "用户", example = "25374")
    @ExcelProperty("用户")
    private String acount;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}