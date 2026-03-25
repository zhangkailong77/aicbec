package com.srwasu.module.race.controller.admin.works.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 作品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WorksRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21588")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "赛事id", example = "30603")
    @ExcelProperty("赛事id")
    private Integer scheduleId;

    @Schema(description = "作品名", example = "芋艿")
    @ExcelProperty("作品名")
    private String name;

    @Schema(description = "作品地址", example = "https://www.iocoder.cn")
    @ExcelProperty("作品地址")
    private String url;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "类型", example = "0是文字类型，1是视频")
    private Integer type;

    @Schema(description = "teamId", requiredMode = Schema.RequiredMode.REQUIRED, example = "21588")
    private Integer teamId;

    @Schema(description = "status")
    private Integer status;

}