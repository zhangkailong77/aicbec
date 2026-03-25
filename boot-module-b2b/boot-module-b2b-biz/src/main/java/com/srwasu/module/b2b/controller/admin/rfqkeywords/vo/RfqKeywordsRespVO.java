package com.srwasu.module.b2b.controller.admin.rfqkeywords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RFQ-个人定制关键词和商机订阅 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RfqKeywordsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4788")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "类别 0-个人定制 1:商机订阅", example = "1")
    @ExcelProperty("类别 0-个人定制 1:商机订阅")
    private Integer type;

    @Schema(description = "字典值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("字典值")
    private String value;

    @Schema(description = "userId", requiredMode = Schema.RequiredMode.REQUIRED, example = "6712")
    @ExcelProperty("userId")
    private Long userId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createDate;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateDate;

}