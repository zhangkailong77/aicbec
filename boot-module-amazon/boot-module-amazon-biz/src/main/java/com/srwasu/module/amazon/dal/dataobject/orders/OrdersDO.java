package com.srwasu.module.amazon.dal.dataobject.orders;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 物流订单 DO
 *
 * @author BOOT源码
 */
@TableName("amazon_orders")
@KeySequence("amazon_orders_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersDO implements Serializable {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 订单号
     */
    private String orderNumber;
    /**
     * 物流类型，0为亚马逊配送，1为卖家自己配送
     */
    private Integer logisticsType;
    /**
     * 始发地国家
     */
    private String originCountry;
    /**
     * 始发地省
     */
    private String originProvince;
    /**
     * 始发地市
     */
    private String originCity;
    /**
     * 始发地地址
     */
    private String originAddress;
    /**
     * 地址2
     */
    private String originAddress2;
    /**
     * 包装类型，0为混装包装，1为原厂包装发货
     */
    private Integer packType;
    /**
     * 目的地国家
     */
    private String destinationCountry;
    /**
     * 目的地省
     */
    private String destinationProvince;
    /**
     * 目的地市
     */
    private String destinationCity;
    /**
     * 目的地地址
     */
    private String destinationAddress;
    /**
     * 下单人
     */
    private String orderPlacer;
    /**
     * 订单状态，1为待确认，2为待支付，3为已付款待发货，4为发货中待收货，5为确认收货
     */
    private Integer orderType;
    /**
     * 审核状态，0为未审核，1为已审核
     */
    private Integer auditStatus;
    /**
     * 仓库id
     */
    private Integer warehouseId;
    /**
     * 卖家id
     */
    private Integer sellerId;
    /**
     * 是否被删除订单，0为健在，1为被删除
     */
    private Integer isLive;
    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;
    /**
     * 最后更新时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
   private Date updateTime;
}
