package com.srwasu.module.b2b.controller.admin.companycustomscase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 公司外贸出口能力--用户案例 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyCustomsCaseRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8776")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "companyId", example = "11611")
    @ExcelProperty("companyId")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "16436")
    @ExcelProperty("exportCapacityId")
    private Long exportCapacityId;

    @Schema(description = "客户名称", example = "芋艿")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "客户所在国家")
    @ExcelProperty("客户所在国家")
    private String country;

    @Schema(description = "产品名称", example = "张三")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "年交易额")
    @ExcelProperty("年交易额")
    private String yearAmount;

    @Schema(description = "合作照片")
    @ExcelProperty("合作照片")
    private String cooperationImg;

    @Schema(description = "交易凭证")
    @ExcelProperty("交易凭证")
    private String transactionReceipt;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}