package com.srwasu.module.b2b.controller.admin.opportunityquotation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - b2b -商机-报价单关系新增/修改 Request VO")
@Data
public class OpportunityQuotationSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14772")
    private Long id;

    @Schema(description = "报价id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "报价id不能为空")
    private String rfqPriceQuotationIds;

    @Schema(description = "商机id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6520")
    @NotNull(message = "商机id不能为空")
    private Long businessOpportunityId;

    @Schema(description = "创建时间")
    private LocalDateTime createDate;

}