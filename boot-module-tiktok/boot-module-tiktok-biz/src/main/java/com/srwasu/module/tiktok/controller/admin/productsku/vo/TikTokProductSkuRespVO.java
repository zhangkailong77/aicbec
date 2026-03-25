package com.srwasu.module.tiktok.controller.admin.productsku.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 商品SKU Response VO")
@Data
@ExcelIgnoreUnannotated
public class TikTokProductSkuRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7053")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "规格选项组合;规格选项组合，多个用,隔开：color,size")
    @ExcelProperty("规格选项组合;规格选项组合，多个用,隔开：color,size")
    private String specOptions;

    @Schema(description = "零售价格", example = "29160")
    @ExcelProperty("零售价格")
    private BigDecimal retailPrice;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private Integer quantity;

    @Schema(description = "关联商品ID", example = "19348")
    @ExcelProperty("关联商品ID")
    private Long productId;

    @Schema(description = "商品名称", example = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;
    @Schema(description = "商品图片IDS", example = "1,2,3")
    @ExcelProperty("商品图片IDS")
    private String productImages;
    @Schema(description = "列表显示商品连接", example = "img url")
    @ExcelProperty("列表显示商品连接")
    private String productFirImgUrl;

    @Schema(description = "创建人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "状态;0：草稿（Darf）、1：审核（Reviewing）、2：暂停（Suspended）、3：在售（live）、4：停售（Deactivated）", example = "1")
    @ExcelProperty("状态;0：草稿（Darf）、1：审核（Reviewing）、2：暂停（Suspended）、3：在售（live）、4：停售（Deactivated）")
    private String status;
    @Schema(description = "卖方SKU", example = "1")
    @ExcelProperty("卖方SKU")
    private String sellerSku;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}