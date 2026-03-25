package com.srwasu.module.ozon.controller.admin.order.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Schema(description = "Ozon管理后台 - 订单分页 Request DTO")
public class OrderPageReqDTO extends PageParam {

    @Schema(description = "订单状态", example = "waiting_for_stock, waiting_for_shipment, in_transit,disputed,delivered")
    private String status;

    @Schema(description = "仓库名称", example = "Warehouse A")
    private String warehouseName;

    @Schema(description = "配送服务提供商", example = "DHL")
    private String deliveryServiceProvider;

    @Schema(description = "配送方式", example = "STANDARD")
    private String deliveryMethodName;

    @Schema(description = "货件编号", example = "SHIP-12345")
    private String shipmentId;

    @Schema(description = "商品目录号", example = "ABC-123")
    private String catalogNumber;

    @Schema(description = "商品名称", example = "Product A")
    private String productName;

    @Schema(description = "订单接收时间（过滤条件）", example = "2023-01-01 12:00:00")
    private Date receivedDate;

    @Schema(description = "生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "比赛ID", example = "123")
    private Long matchId;

    @Schema(description = "店铺ID", example = "123")
    private Long storeId;
}
