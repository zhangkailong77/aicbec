package com.srwasu.module.shopee.controller.admin.message.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - shopee-自动回复内容分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MessagePageReqVO extends PageParam {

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

}