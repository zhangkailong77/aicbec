package com.srwasu.module.ozon.controller.admin.order.dto;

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
@Schema(description = "Ozon管理后台 - Ozon订单新增/修改 Response DTO")
@Data
public class OrderSaveReqDTO {

    @Schema(description = "订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long id;

    @Schema(description = "货件编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "SHIP-12345")
    private String shipmentId;

    @Schema(description = "订单状态", example = "waiting_for_stock, waiting_for_shipment, in_transit,disputed,delivered")
    private String status;

    @Schema(description = "仓库Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "101")
    private Long warehouseId;

    @Schema(description = "配送方式ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long deliveryMethodId;

    @Schema(description = "数量", example = "3")
    private Integer quantity;

    @Schema(description = "商品详情Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "99")
    private Long productDetailId;

    @Schema(description = "价格", example = "199.99")
    private BigDecimal price;

    @Schema(description = "追踪号码", example = "TRACK-1234567890")
    private String traceNumber;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "比赛ID", example = "123")
    private Long matchId;

    @Schema(description = "店铺ID", example = "123")
    private Long storeId;
}
