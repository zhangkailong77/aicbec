package com.srwasu.module.b2b.controller.admin.dictinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b -字典值 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DictInfoRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8440")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "name", example = "芋艿")
    @ExcelProperty("name")
    private String name;

    @Schema(description = "英文名称", example = "芋艿")
    @ExcelProperty("英文名称")
    private String englishName;

    @Schema(description = "类型", example = "1")
    @ExcelProperty("类型")
    private Integer type;

    @Schema(description = "添加时间")
    @ExcelProperty("添加时间")
    private LocalDateTime addTime;

}