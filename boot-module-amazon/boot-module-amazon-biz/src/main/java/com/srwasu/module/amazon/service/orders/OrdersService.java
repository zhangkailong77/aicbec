package com.srwasu.module.amazon.service.orders;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.amazon.controller.admin.orders.vo.OrdersSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.orders.OrdersDO;

import javax.validation.Valid;

/**
 * 物流订单 Service 接口
 *
 * @author BOOT源码
 */
public interface OrdersService {

    /**
     * 创建物流订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createOrders(@Valid OrdersSaveReqVO createReqVO);

    /**
     * 更新物流订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrders(@Valid OrdersSaveReqVO updateReqVO);

    /**
     * 删除物流订单
     *
     * @param id 编号
     */
    void deleteOrders(Integer id);

    /**
     * 获得物流订单
     *
     * @param id 编号
     * @return 物流订单
     */
    OrdersDO getOrders(Integer id);

    /**
     * 获得物流订单分页
     *
     * @param pageReqVO 分页查询
     * @return 物流订单分页
     */
    PageResult<OrdersDO> getOrdersPage(OrdersPageReqVO pageReqVO);

}
