package com.srwasu.module.b2b.controller.admin.dictinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


import java.time.LocalDateTime;

@Schema(description = "管理后台 - b2b -字典值新增/修改 Request VO")
@Data
public class DictInfoSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8440")
    private Integer id;

    @Schema(description = "name", example = "芋艿")
    private String name;

    @Schema(description = "英文名称", example = "芋艿")
    private String englishName;

    @Schema(description = "类型", example = "1")
    private Integer type;

    @Schema(description = "添加时间")
    private LocalDateTime addTime;

}