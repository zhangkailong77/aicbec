package com.srwasu.module.ozon.controller.admin.stock.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author 这货不是酷盖
 */
@Schema(description = "Ozon管理后台 - Ozon库存 Response DTO")
@Data
public class StockRespDTO {
    @Schema(description = "库存ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12345")
    private Long id;

    @Schema(description = "商品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12345")
    private Long productDetailId;

    @Schema(description = "仓库ID", example = "1")
    private Long warehouseId;

    @Schema(description = "商品图片URL", example = "https://example.com/product.jpg")
    private String photo;

    @Schema(description = "商品名称", example = "Ozon商品")
    private String name;

    @Schema(description = "商品目录编号", example = "CAT-1234")
    private String catalogNumber;

    private BigDecimal originalPrice;

    private BigDecimal sellingPrice;

    private Integer quantity;

    private Integer totalQuantity;

    @Schema(description = "是否存在错误", example = "true")
    private Boolean isError;

    @Schema(description = "所属仓库信息")
    private List<WarehouseInfo> ownerWarehouses;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Data
    public static class WarehouseInfo {
        @Schema(description = "库存ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12345")
        private Long stockId;

        @Schema(description = "仓库ID", example = "1")
        private Long warehouseId;

        @Schema(description = "仓库名称", example = "仓库A")
        private String warehouseName;

        @Schema(description = "在仓库中的数量", example = "100")
        private Integer quantity;
    }
}