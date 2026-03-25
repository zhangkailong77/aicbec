package com.srwasu.module.aliexpress.controller.admin.scores.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 速卖通发货退货计分 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScoresRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13485")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "退货分数")
    @ExcelProperty("退货分数")
    private BigDecimal tScore;
    @Schema(description = "退货分数1")
    private BigDecimal tScore1;
    @Schema(description = "退货分数2")
    private BigDecimal tScore2;
    @Schema(description = "发货分数")
    @ExcelProperty("发货分数")
    private BigDecimal fScore;

    @Schema(description = "创建者姓名", example = "李四")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}