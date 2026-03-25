package com.srwasu.module.race.controller.admin.teachers.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = " 竞赛管理后台 - 指导老师表	 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TeachersRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22713")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "指导老师姓名", example = "芋艿")
    @ExcelProperty("指导老师姓名")
    private String name;

    @Schema(description = "电话")
    @ExcelProperty("电话")
    private String phone;

    @Schema(description = "职务")
    @ExcelProperty("职务")
    private String job;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "团队id", example = "6395")
    @ExcelProperty("团队id")
    private Integer teamId;

}