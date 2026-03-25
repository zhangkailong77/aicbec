package com.srwasu.module.b2b.service.order;

import java.util.*;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.module.b2b.controller.admin.order.vo.*;
import com.srwasu.module.b2b.dal.dataobject.order.OrderDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * b2b-交易订单 Service 接口
 *
 * @author BOOT源码
 */
public interface OrderService {

    /**
     * 创建b2b-交易订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid OrderSaveReqVO createReqVO);

    /**
     * 更新b2b-交易订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid OrderSaveReqVO updateReqVO);

    /**
     * 删除b2b-交易订单
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
     * 获得b2b-交易订单
     *
     * @param id 编号
     * @return b2b-交易订单
     */
    OrderDO getOrder(Long id);

    /**
     * 获得b2b-交易订单分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-交易订单分页
     */
    PageResult<OrderDO> getOrderPage(OrderPageReqVO pageReqVO);

    List<Map<String, Object>> culOrderCount(Long userId);
}