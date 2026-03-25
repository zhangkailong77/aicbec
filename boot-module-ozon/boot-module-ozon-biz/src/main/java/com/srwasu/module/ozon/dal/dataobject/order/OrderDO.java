package com.srwasu.module.ozon.dal.dataobject.order;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * ozon订单表
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@TableName("ozon_order")
@Alias("OzonOrderDO")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 货件编号
     */
    private String shipmentId;

    /**
     * 状态 (e.g.,  "waiting_for_stock", "waiting_for_shipment", "in_transit","disputed","delivered")
     */
    private String status;

    /**
     * 发运时间
     */
    private Date shippingTime;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 追踪号码
     */
    private String traceNumber;

    /**
     * 仓库ID，外键 ozon_warehouse.id
     */
    private Long warehouseId;

    /**
     * 订单接收时间
     */
    private Date receivedDate;

    /**
     * 商品详情ID
     */
    private Long productDetailId;

    /**
     * 配送方式ID，外键 ozon_delivery_method.id
     */
    private Long deliveryMethodId;

    /**
     * 是否被删除，0为健在，1为被删除
     */
    private Integer isLive;

    /**
     * 参赛ID
     */
    private Long matchId;

    /**
     * 店铺ID
     */
    private Long storeId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}