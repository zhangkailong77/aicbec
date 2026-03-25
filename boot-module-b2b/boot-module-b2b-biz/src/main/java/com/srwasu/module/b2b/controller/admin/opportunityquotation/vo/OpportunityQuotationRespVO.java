package com.srwasu.module.b2b.controller.admin.opportunityquotation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - b2b -商机-报价单关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OpportunityQuotationRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14772")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "报价id", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报价id")
    private String rfqPriceQuotationIds;

    @Schema(description = "商机id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6520")
    @ExcelProperty("商机id")
    private Long businessOpportunityId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createDate;

}