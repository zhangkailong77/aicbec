package com.srwasu.module.tiktok.controller.admin.productbundles.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - tiktok产品捆绑包 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductBundlesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28551")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "捆绑包名称")
    @ExcelProperty("捆绑包名称")
    private String title;

    @Schema(description = "产品ids")
    @ExcelProperty("产品ids")
    private String productIds;

    @Schema(description = "使用状态 0是未启用 1启用", example = "1")
    @ExcelProperty("使用状态 0是未启用 1启用")
    private Integer status;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "产品列表")
    private List<TikTokProductDO> tikTokProductDOList;

}