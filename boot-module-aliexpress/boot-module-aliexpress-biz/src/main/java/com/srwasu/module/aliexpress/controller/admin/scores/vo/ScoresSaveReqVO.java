package com.srwasu.module.aliexpress.controller.admin.scores.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通发货退货计分新增/修改 Request VO")
@Data
public class ScoresSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13485")
    private Integer id;

    @Schema(description = "退货分数")
    private BigDecimal tScore;
    @Schema(description = "退货分数1")
    private BigDecimal tScore1;
    @Schema(description = "退货分数2")
    private BigDecimal tScore2;
    @Schema(description = "发货分数")
    private BigDecimal fScore;

    @Schema(description = "创建者姓名", example = "李四")
    private String createName;

}