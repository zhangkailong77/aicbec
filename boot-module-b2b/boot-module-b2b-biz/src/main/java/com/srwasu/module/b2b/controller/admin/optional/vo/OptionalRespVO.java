package com.srwasu.module.b2b.controller.admin.optional.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b-关键字 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OptionalRespVO {

    @Schema(description = "id", example = "11140")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "倾向")
    @ExcelProperty("倾向")
    private Integer inclination;

    @Schema(description = "倾向建议")
    @ExcelProperty("倾向建议")
    private Integer inclinationProposal;

    @Schema(description = "潜在数量")
    @ExcelProperty("潜在数量")
    private String potentialQuantity;

    @Schema(description = "推荐原因", example = "32653")
    @ExcelProperty("推荐原因")
    private Integer promoteId;

    @Schema(description = "推荐原因")
    @ExcelProperty("推荐原因")
    private String recommendationReasons;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "是否选择")
    @ExcelProperty("是否选择")
    private Integer isSelect;

    @Schema(description = "类型", example = "1")
    @ExcelProperty("类型")
    private Integer type;

    @Schema(description = "区间")
    @ExcelProperty("区间")
    private String section;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}