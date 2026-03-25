package com.srwasu.module.shopee.service.order;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.shopee.controller.admin.order.vo.*;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.shopee.dal.mysql.order.ShopeeOrderMapper;

import javax.annotation.Resource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * shopee-订单 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ShopeeOrderServiceImpl implements ShopeeOrderService {

    @Autowired
    private ShopeeOrderMapper orderMapper;

    @Override
    public Long createOrder(OrderSaveReqVO createReqVO) {
        // 插入
        ShopeeOrderDO order = BeanUtils.toBean(createReqVO, ShopeeOrderDO.class);
        orderMapper.insert(order);
        // 返回
        return order.getId();
    }

    @Override
    public void updateOrder(OrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        ShopeeOrderDO updateObj = BeanUtils.toBean(updateReqVO, ShopeeOrderDO.class);
        orderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        orderMapper.deleteById(id);
    }

    private void validateOrderExists(Long id) {
        if (orderMapper.selectById(id) == null) {
            //throw exception(ORDER_NOT_EXISTS);
        }
    }

    @Override
    public ShopeeOrderDO getOrder(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public PageResult<ShopeeOrderDO> getOrderPage(OrderPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopeeOrderDO> queryWrapperX = new LambdaQueryWrapperX<ShopeeOrderDO>()
                .eqIfPresent(ShopeeOrderDO::getSId, reqVO.getSId())
                .eqIfPresent(ShopeeOrderDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ShopeeOrderDO::getOwner, reqVO.getOwner())
                .eqIfPresent(ShopeeOrderDO::getPrice, reqVO.getPrice())
                .eqIfPresent(ShopeeOrderDO::getBank, reqVO.getBank())
                .eqIfPresent(ShopeeOrderDO::getStatusChinese, reqVO.getStatusChinese())
                .eqIfPresent(ShopeeOrderDO::getChanel, reqVO.getChanel())
                .eqIfPresent(ShopeeOrderDO::getOrderNumber, reqVO.getOrderNumber())
                .betweenIfPresent(ShopeeOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ShopeeOrderDO::getPrintFlag, reqVO.getPrintFlag())
                .eqIfPresent(ShopeeOrderDO::getReason, reqVO.getReason())
                .eqIfPresent(ShopeeOrderDO::getRefundAmount, reqVO.getRefundAmount())
                .eqIfPresent(ShopeeOrderDO::getCompensationAmount, reqVO.getCompensationAmount())
                .eqIfPresent(ShopeeOrderDO::getRefundType, reqVO.getRefundType())
                .eqIfPresent(ShopeeOrderDO::getFlag, reqVO.getFlag())
                .eqIfPresent(ShopeeOrderDO::getLogistics, reqVO.getLogistics())
                .orderByDesc(ShopeeOrderDO::getId);
        PageParam param=new PageParam();
        param.setPageSize(reqVO.getPageSize());
        param.setPageNo(reqVO.getPageNo());
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            queryWrapperX.inIfPresent(ShopeeOrderDO::getStatus, Arrays.asList(reqVO.getStatus().split(",")));
        }
        return orderMapper.selectPage(param,queryWrapperX);
    }

    @Override
    public PageResult<ShopeeOrderDO> getOrderAllPage(OrderPageReqVO pageReqVO) {
        return orderMapper.selectPage(pageReqVO);
    }

}