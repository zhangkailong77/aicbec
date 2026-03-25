package com.srwasu.module.aliexpress.service.cart;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.cart.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.cart.CartDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-我的购物车 Service 接口
 *
 * @author BOOT源码
 */
public interface CartService {

    /**
     * 创建速卖通-我的购物车
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCart(@Valid CartSaveReqVO createReqVO);

    /**
     * 更新速卖通-我的购物车
     *
     * @param updateReqVO 更新信息
     */
    void updateCart(@Valid CartSaveReqVO updateReqVO);

    /**
     * 删除速卖通-我的购物车
     *
     * @param id 编号
     */
    void deleteCart(Long id);

    /**
     * 获得速卖通-我的购物车
     *
     * @param id 编号
     * @return 速卖通-我的购物车
     */
    CartDO getCart(Long id);

    /**
     * 获得速卖通-我的购物车分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-我的购物车分页
     */
    PageResult<CartDO> getCartPage(CartPageReqVO pageReqVO);

}