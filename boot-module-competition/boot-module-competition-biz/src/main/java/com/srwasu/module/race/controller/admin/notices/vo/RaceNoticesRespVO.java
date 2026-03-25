package com.srwasu.module.race.controller.admin.notices.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 通知公告 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RaceNoticesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21427")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "标题名", example = "李四")
    @ExcelProperty("标题名")
    private String name;

    @Schema(description = "内容")
    @ExcelProperty("内容")
    private String content;
    @Schema(description = "图片")
    private String imgs;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}