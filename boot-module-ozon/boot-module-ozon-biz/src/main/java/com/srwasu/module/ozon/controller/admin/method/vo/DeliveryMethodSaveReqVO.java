package com.srwasu.module.ozon.controller.admin.method.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/05
 **/
@Schema(description = "Ozon管理后台 - Ozon配送方式新增/修改 Request VO")
@Data
public class DeliveryMethodSaveReqVO {

    @Schema(description = "配送方式ID", example = "1")
    private Long id;

    @Schema(description = "仓库ID", example = "1")
    private Long warehouseId;

    @Schema(description = "配送方式名称", example = "Standard Shipping")
    private String name;

    @Schema(description = "配送方式状态", example = "active, inactive")
    private String status;

    @Schema(description = "订单数量", example = "120")
    private Integer orderCount;

    @Schema(description = "配送服务ID", example = "345")
    private Integer deliveryServiceId;

    @Schema(description = "配送服务提供商名称", example = "DHL")
    private String deliveryServiceProvider;

    @Schema(description = "发运地点名称", example = "Warehouse 1")
    private String shippingPointName;

    @Schema(description = "发运地点地址", example = "123 Main St, City")
    private String shippingPointAddress;

    @Schema(description = "发运地点ID", example = "567")
    private Integer shippingPointId;

    @Schema(description = "发运时间", example = "15:30")
    private String shippingTime;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "比赛ID", example = "123")
    private Long matchId;

    @Schema(description = "店铺ID", example = "123")
    private Long storeId;

    @Schema(description = "配送方式类型", example = "Extra Small")
    private String categoryName;
}
