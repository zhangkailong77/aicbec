package com.srwasu.module.b2b.controller.admin.companyexhibition.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 公司展会 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyExhibitionRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23494")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "25688")
    @ExcelProperty("companyId")
    private Long comid;

    @Schema(description = "展会名称", example = "王五")
    @ExcelProperty("展会名称")
    private String exhibitionName;

    @Schema(description = "参展年份")
    @ExcelProperty("参展年份")
    private Integer exhibitionYear;

    @Schema(description = "展会月份")
    @ExcelProperty("展会月份")
    private Integer exhibitionMonth;

    @Schema(description = "展会国家")
    @ExcelProperty("展会国家")
    private String exhibitionCountry;

    @Schema(description = "展会详情")
    @ExcelProperty("展会详情")
    private String exhibitionContent;

    @Schema(description = "参展照片")
    @ExcelProperty("参展照片")
    private String exhibitionImg;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}