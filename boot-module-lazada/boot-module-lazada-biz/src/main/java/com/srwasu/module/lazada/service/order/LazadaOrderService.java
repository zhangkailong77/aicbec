package com.srwasu.module.lazada.service.order;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.order.vo.*;
import com.srwasu.module.lazada.dal.dataobject.order.LazadaOrderDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada-订单 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaOrderService {

    /**
     * 创建lazada-订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid OrderSaveReqVO createReqVO);

    /**
     * 更新lazada-订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid OrderSaveReqVO updateReqVO);

    /**
     * 删除lazada-订单
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
     * 获得lazada-订单
     *
     * @param id 编号
     * @return lazada-订单
     */
    LazadaOrderDO getOrder(Long id);

    /**
     * 获得lazada-订单分页
     *
     * @param pageReqVO 分页查询
     * @return lazada-订单分页
     */
    PageResult<LazadaOrderDO> getOrderPage(OrderPageReqVO pageReqVO);

}