package com.srwasu.module.aliexpress.service.cart.impl;

import com.srwasu.module.aliexpress.service.cart.CartService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.cart.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.cart.CartDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.cart.CartMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-我的购物车 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CartServiceImpl implements CartService {

    @Resource
    private CartMapper cartMapper;

    @Override
    public Long createCart(CartSaveReqVO createReqVO) {
        // 插入
        CartDO cart = BeanUtils.toBean(createReqVO, CartDO.class);
        cartMapper.insert(cart);
        // 返回
        return cart.getId();
    }

    @Override
    public void updateCart(CartSaveReqVO updateReqVO) {
        // 校验存在
        validateCartExists(updateReqVO.getId());
        // 更新
        CartDO updateObj = BeanUtils.toBean(updateReqVO, CartDO.class);
        cartMapper.updateById(updateObj);
    }

    @Override
    public void deleteCart(Long id) {
        // 校验存在
        validateCartExists(id);
        // 删除
        cartMapper.deleteById(id);
    }

    private void validateCartExists(Long id) {
        if (cartMapper.selectById(id) == null) {
            throw exception(CART_NOT_EXISTS);
        }
    }

    @Override
    public CartDO getCart(Long id) {
        return cartMapper.selectById(id);
    }

    @Override
    public PageResult<CartDO> getCartPage(CartPageReqVO pageReqVO) {
        return cartMapper.selectPage(pageReqVO);
    }

}