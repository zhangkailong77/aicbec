package com.srwasu.module.shopee.controller.admin.message.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - shopee-自动回复内容 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MessageRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20121")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "s_id", example = "3745")
    @ExcelProperty("s_id")
    private Long sId;

    @Schema(description = "离线自动回复内动")
    @ExcelProperty("离线自动回复内动")
    private String offlineMessage;

    @Schema(description = "预设回复内容")
    @ExcelProperty("预设回复内容")
    private String preperyMessage;

    @Schema(description = "选择日期")
    @ExcelProperty("选择日期")
    private String selectDay;

    @Schema(description = "时段")
    @ExcelProperty("时段")
    private String hour;

    private Integer openFlag;

    private Integer flag;

}