package com.srwasu.module.tiktok.controller.admin.sellerapplication.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok卖家资质新增/修改 Request VO")
@Data
public class SellerApplicationSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "81")
    private Integer id;

    @Schema(description = "公司名称", example = "王五")
    private String companyName;

    @Schema(description = "公司注册文件图片url ")
    private String imgs;

    @Schema(description = "到期时间")
    private LocalDateTime endTime;

    @Schema(description = "公司注册号码")
    private String number;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "业务类型", example = "2")
    private String type;

}