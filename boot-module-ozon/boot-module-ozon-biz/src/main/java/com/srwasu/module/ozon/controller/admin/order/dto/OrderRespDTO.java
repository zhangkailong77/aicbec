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
@Schema(description = "Ozon管理后台 - Ozon订单 Response DTO")
@Data
public class OrderRespDTO {

    @Schema(description = "订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30231")
    private Long id;

    @Schema(description = "货件编号", example = "SHIP-12345")
    private String shipmentId;

    @Schema(description = "订单状态", example = "waiting_for_stock, waiting_for_shipment, in_transit,disputed,delivered")
    private String status;

    @Schema(description = "发运时间", example = "2025-01-16 12:00:00")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date shippingTime;

    @Schema(description = "数量", example = "3")
    private Integer quantity;

    @Schema(description = "价格", example = "199.99")
    private BigDecimal price;

    @Schema(description = "追踪号码", example = "TRACK-1234567890")
    private String traceNumber;

    @Schema(description = "仓库名称", example = "仓库A")
    private String warehouseName;

    @Schema(description = "物流服务提供商名称", example = "DHL")
    private String deliveryServiceProvider;

    @Schema(description = "订单接收时间", example = "2025-01-17")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date receivedDate;

    @Schema(description = "商品目录编号", example = "CAT-1234")
    private String catalogNumber;

    @Schema(description = "商品名称", example = "Ozon商品")
    private String productName;

    @Schema(description = "配送方式", example = "Standard")
    private String deliveryMethodName;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
