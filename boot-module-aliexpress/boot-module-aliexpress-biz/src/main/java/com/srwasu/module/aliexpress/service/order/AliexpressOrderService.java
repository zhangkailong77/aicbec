package com.srwasu.module.aliexpress.service.order;

import com.srwasu.module.aliexpress.controller.admin.order.vo.*;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * 速卖通-订单 Service 接口
 *
 * @author BOOT源码
 */
public interface AliexpressOrderService {

    /**
     * 创建速卖通-订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid OrderSaveReqVO createReqVO);

    /**
     * 更新速卖通-订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid OrderSaveReqVO updateReqVO);

    /**
     * 删除速卖通-订单
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
     * 获得速卖通-订单
     *
     * @param id 编号
     * @return 速卖通-订单
     */
    OrderRespVO getOrder(Long id);

    /**
     * 获得速卖通-订单分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-订单分页
     */
    PageResult<OrderRespVO> getOrderPage(OrderPageReqVO pageReqVO);
    /**
     * 速卖通 - 交易订单 提醒发货
     *
     * @param id 交易订单ID templateId物流模板ID
     * @return
     */
    Boolean reminderDelivery(String id, String templateId);
    /**
     * 速卖通 - 交易订单 提醒收货
     *
     * @param id 交易订单ID
     * @return
     */
    Boolean reminderReceive(String id);
}