package com.srwasu.module.tiktok.controller.admin.productsku.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品SKU分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TikTokProductSkuPageReqVO extends PageParam {

    @Schema(description = "规格选项组合;规格选项组合，多个用,隔开：color,size")
    private String specOptions;

    @Schema(description = "零售价格", example = "29160")
    private BigDecimal retailPrice;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "关联商品ID", example = "19348")
    private Long productId;

    @Schema(description = "创建人姓名", example = "芋艿")
    private String createName;

    @Schema(description = "状态;0：草稿（Darf）、1：审核（Reviewing）、2：暂停（Suspended）、3：在售（live）、4：停售（Deactivated）", example = "1")
    private String status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "Search a product name,ID or seller sku", example = "搜索框搜素字段")
    private String assemblySearch;
    @Schema(description = "卖方SKU", example = "1")
    private String sellerSku;

}