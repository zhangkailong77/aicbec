package com.srwasu.module.amazon.controller.admin.warehouses.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "亚马逊管理后台 - 亚马逊仓库 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WarehousesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "仓库名称", example = "芋艿")
    @ExcelProperty("仓库名称")
    private String name;

    @Schema(description = "国家")
    @ExcelProperty("国家")
    private String country;

    @Schema(description = "城市")
    @ExcelProperty("城市")
    private String city;

    @Schema(description = "省")
    @ExcelProperty("省")
    private String province;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "全名地址")
    @ExcelProperty("全名地址")
    private String fullAddress;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
