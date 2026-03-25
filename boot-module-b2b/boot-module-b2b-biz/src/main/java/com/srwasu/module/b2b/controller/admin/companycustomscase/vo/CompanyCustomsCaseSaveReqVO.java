package com.srwasu.module.b2b.controller.admin.companycustomscase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Schema(description = "管理后台 - 公司外贸出口能力--用户案例新增/修改 Request VO")
@Data
public class CompanyCustomsCaseSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8776")
    private Long id;

    @Schema(description = "companyId", example = "11611")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "16436")
    private Long exportCapacityId;

    @Schema(description = "客户名称", example = "芋艿")
    private String customerName;

    @Schema(description = "客户所在国家")
    private String country;

    @Schema(description = "产品名称", example = "张三")
    private String productName;

    @Schema(description = "年交易额")
    private String yearAmount;

    @Schema(description = "合作照片")
    private String cooperationImg;

    @Schema(description = "交易凭证")
    private String transactionReceipt;

}