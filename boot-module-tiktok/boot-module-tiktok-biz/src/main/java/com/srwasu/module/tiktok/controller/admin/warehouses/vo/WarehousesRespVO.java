package com.srwasu.module.tiktok.controller.admin.warehouses.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok仓库 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WarehousesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27790")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "仓库类型，0是提货 1是退货", example = "1")
    @ExcelProperty("仓库类型，0是提货 1是退货")
    private Integer type;

    @Schema(description = "仓库名称", example = "张三")
    @ExcelProperty("仓库名称")
    private String wName;

    @Schema(description = "仓库代码")
    @ExcelProperty("仓库代码")
    private String wCode;

    @Schema(description = "联系人", example = "李四")
    @ExcelProperty("联系人")
    private String name;

    @Schema(description = "电话")
    @ExcelProperty("电话")
    private String phone;

    @Schema(description = "仓库地址详细")
    @ExcelProperty("仓库地址详细")
    private String address1;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "国家省市邮编")
    @ExcelProperty("国家省市邮编")
    private String address2;

    @Schema(description = "状态", example = "2")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}