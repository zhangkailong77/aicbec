package com.srwasu.module.ozon.controller.admin.stock.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 这货不是酷盖
 */
@Schema(description = "Ozon管理后台 - Ozon库存新增/修改 Response DTO")
@Data
public class StockSaveReqDTO {

    @Schema(description = "库存ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long id;

    @Schema(description = "仓库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long warehouseId;

    @Schema(description = "商品详情ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long productDetailId;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Integer stockQuantity;

    @Schema(description = "比赛ID", example = "123")
    private Long matchId;

    @Schema(description = "店铺ID", example = "123")
    private Long storeId;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
