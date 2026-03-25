package com.srwasu.module.tiktok.controller.admin.productsku.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 商品SKU新增/修改 Request VO")
@Data
public class TikTokProductSkuSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7053")
    private Long id;

    @Schema(description = "规格选项组合;规格选项组合，多个用,隔开：color,size")
    private String specOptions;

    @Schema(description = "零售价格", example = "29160")
    private BigDecimal retailPrice;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "关联商品ID", example = "19348")
    private Long productId;

    @Schema(description = "状态;0：草稿（Darf）、1：审核（Reviewing）、2：暂停（Suspended）、3：在售（live）、4：停售（Deactivated）", example = "1")
    private String status;
    @Schema(description = "卖方SKU", example = "1")
    private String sellerSku;


    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "创建人姓名不能为空")
    private String createName;

}