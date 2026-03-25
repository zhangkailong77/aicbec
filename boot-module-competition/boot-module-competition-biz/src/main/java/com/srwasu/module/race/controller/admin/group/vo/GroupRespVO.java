package com.srwasu.module.race.controller.admin.group.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 赛程分组 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GroupRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26439")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "赛程id", example = "22529")
    @ExcelProperty("赛程id")
    private Integer sId;

    @Schema(description = "评委ids")
    @ExcelProperty("评委ids")
    private String jIds;

    @Schema(description = "团队ids")
    @ExcelProperty("团队ids")
    private String tIds;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}