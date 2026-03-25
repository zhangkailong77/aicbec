package com.srwasu.module.shopee.service.order;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.order.vo.*;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * shopee-订单 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeOrderService {

    /**
     * 创建shopee-订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid OrderSaveReqVO createReqVO);

    /**
     * 更新shopee-订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid OrderSaveReqVO updateReqVO);

    /**
     * 删除shopee-订单
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
     * 获得shopee-订单
     *
     * @param id 编号
     * @return shopee-订单
     */
    ShopeeOrderDO getOrder(Long id);

    /**
     * 获得shopee-订单分页
     *
     * @param pageReqVO 分页查询
     * @return shopee-订单分页
     */
    PageResult<ShopeeOrderDO> getOrderPage(OrderPageReqVO pageReqVO);

    PageResult<ShopeeOrderDO> getOrderAllPage(OrderPageReqVO pageReqVO);
}