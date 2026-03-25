package com.srwasu.module.aliexpress.service.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
import com.srwasu.module.aliexpress.controller.admin.sellerinfo.vo.SellerInfoRespVO;
import com.srwasu.module.aliexpress.dal.dataobject.buyerinfo.BuyerInfoDO;
import com.srwasu.module.aliexpress.dal.dataobject.sellerinfo.SellerInfoDO;
import com.srwasu.module.aliexpress.dal.mysql.buyerinfo.BuyerInfoMapper;
import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsImgRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import com.srwasu.module.aliexpress.service.order.AliexpressOrderService;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.order.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.order.AliexprssOrderDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.order.AliexprssOrderMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-订单 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
@Component("aliexpressOrderService")
public class AliexpressOrderServiceImpl implements AliexpressOrderService {

    @Resource
    private AliexprssOrderMapper aliexprssOrderMapper;
    @Resource
    private BuyerInfoMapper buyerInfoMapper;
    @Resource
    private SellerInfoMapper sellerInfoMapper;
    @Resource
    private GoodsImgRefMapper imgRefMapper;

    @Override
    public Long createOrder(OrderSaveReqVO createReqVO) {
        // 插入
        AliexprssOrderDO order = BeanUtils.toBean(createReqVO, AliexprssOrderDO.class);
        aliexprssOrderMapper.insert(order);
        // 返回
        return order.getId();
    }

    @Override
    public void updateOrder(OrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        AliexprssOrderDO updateObj = BeanUtils.toBean(updateReqVO, AliexprssOrderDO.class);
        aliexprssOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        aliexprssOrderMapper.deleteById(id);
    }

    private void validateOrderExists(Long id) {
        if (aliexprssOrderMapper.selectById(id) == null) {
            throw exception(ORDER_NOT_EXISTS);
        }
    }

    @Override
    public OrderRespVO getOrder(Long id) {
        OrderRespVO orderRespVO = aliexprssOrderMapper.getOrderDetailById(id.toString());
        if (Objects.nonNull(orderRespVO.getBuyerId())) {
            BuyerInfoDO buyerInfoDO = buyerInfoMapper.selectById(orderRespVO.getBuyerId());
            orderRespVO.setBuyerInfo(BeanUtils.toBean(buyerInfoDO, BuyerInfoRespVO.class));
        }
        if (Objects.nonNull(orderRespVO.getSellerId())) {
            SellerInfoDO sellerInfoDO = sellerInfoMapper.selectById(orderRespVO.getSellerId());
            orderRespVO.setSellerInfo(BeanUtils.toBean(sellerInfoDO, SellerInfoRespVO.class));
        }
        return orderRespVO;
    }

    @Override
    public Boolean reminderReceive(String id) {
        // 校验存在
        AliexprssOrderDO orderDO = aliexprssOrderMapper.selectById(id);
        if (Objects.isNull(orderDO)) {
            throw exception(ORDER_NOT_EXISTS);
        }
        // 如果状态不为待发货
        if (!DictTypeConstants.TWO.equals(orderDO.getStatus().toString())) {
            throw exception(ORDER_STATUS_CHANGED);
        }
        int update = aliexprssOrderMapper.update(null, Wrappers.<AliexprssOrderDO>lambdaUpdate().set(AliexprssOrderDO::getStatus, DictTypeConstants.THREE).eq(AliexprssOrderDO::getId, id));
        return update > 0;
    }

    /*
           TODO 交易订单 提醒发货的时候需要修改订单状态为 待收货
         */
    @Override
    public Boolean reminderDelivery(String id, String templateId) {
        // 校验存在
        AliexprssOrderDO orderDO = aliexprssOrderMapper.selectById(id);
        if (Objects.isNull(orderDO)) {
            throw exception(ORDER_NOT_EXISTS);
        }
        // 如果状态不为待发货
        if (!DictTypeConstants.ONE.equals(orderDO.getStatus().toString())) {
            throw exception(ORDER_STATUS_CHANGED);
        }
        int update = aliexprssOrderMapper.update(null, Wrappers.<AliexprssOrderDO>lambdaUpdate().set(AliexprssOrderDO::getFreightTempalteId, templateId).set(AliexprssOrderDO::getStatus, DictTypeConstants.TWO).eq(AliexprssOrderDO::getId, id));
        return update > 0;
    }

    @Override
    public PageResult<OrderRespVO> getOrderPage(OrderPageReqVO pageReqVO) {
        IPage<OrderRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        SellerInfoDO sellerInfoDO = sellerInfoMapper.selectOne(new QueryWrapper<SellerInfoDO>().eq("deleted", DictTypeConstants.ZERO).orderByDesc("create_time").last(" limit 1"));
        if (!ObjectUtils.isEmpty(sellerInfoDO)){
            //pageReqVO.setSellerId(sellerInfoDO.getId());
            Page<OrderRespVO> orderDOS = aliexprssOrderMapper.listPage(mpPage, pageReqVO);
            List<OrderRespVO> records = mpPage.getRecords();
            records.forEach(item -> {
                item.setGoodsFirImg(imgRefMapper.queryGoodsFirstImg(item.getGoodsId().toString()));
            });
            // 转换返回
            return new PageResult<OrderRespVO>(mpPage.getRecords(), orderDOS.getTotal());
        }
        return  null;

    }


}