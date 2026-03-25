package com.srwasu.module.amazon.controller.admin.country.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "亚马逊管理后台 - 国家列 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CountryRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "307")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "国家名称", example = "芋艿")
    @ExcelProperty("国家名称")
    private String countryName;

    @Schema(description = "国家照片")
    @ExcelProperty("国家照片")
    private String countryImg;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}