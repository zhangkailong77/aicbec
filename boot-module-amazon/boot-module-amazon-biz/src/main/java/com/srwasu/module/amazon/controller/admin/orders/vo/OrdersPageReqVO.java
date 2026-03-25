package com.srwasu.module.amazon.controller.admin.orders.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 物流订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrdersPageReqVO extends PageParam {

    @Schema(description = "订单号")
    private String orderNumber;

    @Schema(description = "物流类型，0为亚马逊配送，1为卖家自己配送", example = "2")
    private Integer logisticsType;

    @Schema(description = "始发地国家")
    private String originCountry;

    @Schema(description = "始发地省")
    private String originProvince;

    @Schema(description = "始发地市")
    private String originCity;

    @Schema(description = "始发地地址")
    private String originAddress;

    @Schema(description = "地址2")
    private String originAddress2;

    @Schema(description = "包装类型，0为混装包装，1为原厂包装发货", example = "1")
    private Integer packType;

    @Schema(description = "目的地国家")
    private String destinationCountry;

    @Schema(description = "目的地省")
    private String destinationProvince;

    @Schema(description = "目的地市")
    private String destinationCity;

    @Schema(description = "目的地地址")
    private String destinationAddress;

    @Schema(description = "下单人")
    private String orderPlacer;

    @Schema(description = "订单状态，1为待确认，2为待支付，3为已付款待发货，4为发货中待收货，5为确认收货", example = "2")
    private Integer orderType;

    @Schema(description = "审核状态，0为未审核，1为已审核", example = "1")
    private Integer auditStatus;

    @Schema(description = "下单日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

    @Schema(description = "仓库id", example = "2367")
    private Integer warehouseId;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;

    @Schema(description = "是否被删除订单，0为健在，1为被删除")
    private Integer isLive;

}
