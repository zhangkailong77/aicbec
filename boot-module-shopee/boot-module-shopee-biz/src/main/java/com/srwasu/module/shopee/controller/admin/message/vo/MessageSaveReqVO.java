package com.srwasu.module.shopee.controller.admin.message.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - shopee-自动回复内容新增/修改 Request VO")
@Data
public class MessageSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20121")
    private Long id;

    @Schema(description = "s_id", example = "3745")
    private Long sId;

    @Schema(description = "离线自动回复内动")
    private String offlineMessage;

    @Schema(description = "预设回复内容")
    private String preperyMessage;

    @Schema(description = "选择日期")
    private String selectDay;

    @Schema(description = "时段")
    private String hour;

    private Integer openFlag;

    private Integer flag;

}