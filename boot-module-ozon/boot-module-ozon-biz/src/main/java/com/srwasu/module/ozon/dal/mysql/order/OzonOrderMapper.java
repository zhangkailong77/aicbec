package com.srwasu.module.ozon.dal.mysql.order;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderRespDTO;
import com.srwasu.module.ozon.controller.admin.order.vo.OrderCountVO;
import com.srwasu.module.ozon.dal.dataobject.order.OrderDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 * ozon订单表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonOrderMapper extends BaseMapperX<OrderDO> {
    @Select("SELECT " +
            "    o.id, " +
            "    o.shipment_id AS shipmentId, " +
            "    o.status, " +
            "    o.shipping_time AS shippingTime, " +
            "    o.quantity, " +
            "    o.price, " +
            "    o.trace_number AS traceNumber, " +
            "    o.received_date AS receivedDate, " +
            "    o.create_time AS createTime, " +
            "    w.name AS warehouseName, " +
            "    d.name AS deliveryMethodName, " +
            "    d.delivery_service_provider AS deliveryServiceProvider, " +
            "    pd.sku AS catalogNumber, " +
            "    p.name AS productName " +
            "FROM ozon_order o " +
            "INNER JOIN ozon_warehouse w ON o.warehouse_id = w.id " +
            "INNER JOIN ozon_delivery_method d ON o.delivery_method_id = d.id " +
            "INNER JOIN ozon_product_detail pd ON o.product_detail_id = pd.id " +
            "INNER JOIN ozon_product p ON pd.product_id = p.id " +
            "WHERE o.is_live = 0 " +
            "AND o.match_id = #{matchId} " +
            "AND o.store_id = #{storeId}")
    List<OrderRespDTO> getAllOrders(@Param("storeId") Long storeId, @Param("matchId") Long matchId);

    @Select("SELECT " +
            "    o.id AS orderId, " +
            "    o.shipment_id AS shipmentId, " +
            "    o.status, " +
            "    o.shipping_time AS shippingTime, " +
            "    o.quantity, " +
            "    o.price, " +
            "    o.trace_number AS traceNumber, " +
            "    o.received_date AS receivedDate, " +
            "    o.create_time AS createTime, " +
            "    w.name AS warehouseName, " +
            "    d.name AS deliveryMethodName, " +
            "    d.delivery_service_provider AS deliveryServiceProvider, " +
            "    pd.sku AS catalogNumber, " +
            "    p.name AS productName " +
            "FROM ozon_order o " +
            "INNER JOIN ozon_warehouse w ON o.warehouse_id = w.id " +
            "INNER JOIN ozon_delivery_method d ON o.delivery_method_id = d.id " +
            "INNER JOIN ozon_product_detail pd ON o.product_detail_id = pd.id " +
            "INNER JOIN ozon_product p ON pd.id = p.id " +
            "WHERE o.is_live = 0 " +
            "AND o.order_id = #{orderId} " +
            "AND o.match_id = #{matchId} " +
            "AND o.store_id = #{storeId}")
    OrderRespDTO getOrderById(@Param("orderId") Long orderId, @Param("storeId") Long storeId, @Param("matchId") Long matchId);

    @Select("SELECT delivery_method_id, COUNT(*) as order_count " +
            "FROM ozon_order " +
            "WHERE match_id = #{matchId} " +
            "AND store_id = #{storeId} " +
            "AND is_live = 0 " +
            "AND status = 'waiting_for_stock' " +
            "GROUP BY delivery_method_id")
    List<OrderCountVO> countOrderGroupByMethod(@Param("storeId") Long storeId, @Param("matchId") Long matchId);

    @Update("UPDATE ozon_order SET is_live = 1 WHERE delivery_method_id = #{deliveryMethodId} AND store_id = #{storeId} AND match_id = #{matchId}")
    Integer updateOrderIsLiveByDeliveryMethodId(@Param("deliveryMethodId") Long deliveryMethodId, @Param("storeId") Long storeId, @Param("matchId") Long matchId);

    @Update({
            "UPDATE ozon_order o " +
                    "SET o.is_live = 1 " +
                    "WHERE o.delivery_method_id IN ( " +
                    "   SELECT id FROM ozon_delivery_method " +
                    "   WHERE warehouse_id = #{warehouseId} " +
                    "   AND store_id = #{storeId} " +
                    "   AND match_id = #{matchId} " +
                    ") " +
                    "AND o.is_live = 0"
    })
    Integer updateOrderIsLiveByWarehouseId(@Param("warehouseId") Long warehouseId, @Param("storeId") Long storeId, @Param("matchId") Long matchId);
}