package com.srwasu.module.tiktok.service.orders;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersRespVO;
import com.srwasu.module.tiktok.controller.admin.orders.vo.OrdersSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.orders.TiktokOrdersDO;

import javax.validation.Valid;

/**
 * tiktok订单 Service 接口
 *
 * @author 管理员账号
 */
public interface TiktokOrdersService {

    /**
     * 创建tiktok订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrders(@Valid OrdersSaveReqVO createReqVO);

    /**
     * 更新tiktok订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOrders(@Valid OrdersSaveReqVO updateReqVO);

    /**
     * 删除tiktok订单
     *
     * @param id 编号
     */
    void deleteOrders(Long id);

    /**
     * 获得tiktok订单
     *
     * @param id 编号
     * @return tiktok订单
     */
    TiktokOrdersDO getOrders(Long id);

    /**
     * 获得tiktok订单分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok订单分页
     */
    PageResult<OrdersRespVO> getOrdersPage(OrdersPageReqVO pageReqVO);

}