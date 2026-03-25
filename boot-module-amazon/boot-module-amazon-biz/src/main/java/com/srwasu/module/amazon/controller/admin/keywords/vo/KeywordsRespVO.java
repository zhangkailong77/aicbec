package com.srwasu.module.amazon.controller.admin.keywords.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;
import java.util.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.*;

@Schema(description = "亚马逊管理后台 - 关键词 Response VO")
@Data
@ExcelIgnoreUnannotated
public class KeywordsRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18821")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "类型，0否定类型", example = "1")
    @ExcelProperty("类型，0否定类型")
    private Integer type;

    @Schema(description = "关键字名称")
    @ExcelProperty("关键字名称")
    private String keyword;

    @Schema(description = "广告id", example = "23570")
    @ExcelProperty("广告id")
    private Integer refAdvertiseId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
