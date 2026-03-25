package com.srwasu.module.ozon.service.order;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderRespDTO;
import com.srwasu.module.ozon.controller.admin.order.dto.OrderSaveReqDTO;
import com.srwasu.module.ozon.dal.dataobject.order.OrderDO;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * ozon订单表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IOrderService extends IService<OrderDO> {
    List<OrderRespDTO> getAllOrders(Long storeId, Long matchId) ;

    Map<String, List<Map<String, Object>>> getOrderFilterOptions(Long storeId, Long matchId);

    void assignTraceNumber(Long orderId, OrderSaveReqDTO reqDTO, Long storeId, Long matchId);

    Long createOrder(OrderSaveReqDTO newData);

    OrderRespDTO getOrderById(Long orderId,Long storeId, Long matchId);

}
