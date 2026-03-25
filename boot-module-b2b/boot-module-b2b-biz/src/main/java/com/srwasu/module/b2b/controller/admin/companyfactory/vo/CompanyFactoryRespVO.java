package com.srwasu.module.b2b.controller.admin.companyfactory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 公司合作厂家 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyFactoryRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6501")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "companyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "1319")
    @ExcelProperty("companyId")
    private Long comid;

    @Schema(description = "工厂名", example = "李四")
    @ExcelProperty("工厂名")
    private String factoryName;

    @Schema(description = "合同")
    @ExcelProperty("合同")
    private String contract;

    @Schema(description = "合作年限")
    @ExcelProperty("合作年限")
    private Integer cooperationYears;

    @Schema(description = "上年合作金额")
    @ExcelProperty("上年合作金额")
    private String cooperationAmount;

    @Schema(description = "合作工厂供应详细")
    @ExcelProperty("合作工厂供应详细")
    private String detail;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}