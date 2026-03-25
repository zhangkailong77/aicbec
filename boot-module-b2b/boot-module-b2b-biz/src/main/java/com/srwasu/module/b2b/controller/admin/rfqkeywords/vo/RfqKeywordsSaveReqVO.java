package com.srwasu.module.b2b.controller.admin.rfqkeywords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - RFQ-个人定制关键词和商机订阅新增/修改 Request VO")
@Data
public class RfqKeywordsSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4788")
    private Long id;

    @Schema(description = "类别 0-个人定制 1:商机订阅", example = "1")
    private Integer type;

    @Schema(description = "字典值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "字典值不能为空")
    private String value;

    @Schema(description = "userId", requiredMode = Schema.RequiredMode.REQUIRED, example = "6712")
    @NotNull(message = "userId不能为空")
    private Long userId;

    @Schema(description = "创建时间")
    private LocalDateTime createDate;

    @Schema(description = "更新时间")
    private LocalDateTime updateDate;

}