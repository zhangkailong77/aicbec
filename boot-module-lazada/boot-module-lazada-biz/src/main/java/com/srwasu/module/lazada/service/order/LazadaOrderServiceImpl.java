package com.srwasu.module.lazada.service.order;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.lazada.controller.admin.order.vo.*;
import com.srwasu.module.lazada.dal.dataobject.order.LazadaOrderDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.lazada.dal.mysql.order.LazadaOrderMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * lazada-订单 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class LazadaOrderServiceImpl implements LazadaOrderService {

    @Resource
    private LazadaOrderMapper lazadaOrderMapper;

    @Override
    public Long createOrder(OrderSaveReqVO createReqVO) {
        // 插入
        LazadaOrderDO order = BeanUtils.toBean(createReqVO, LazadaOrderDO.class);
        lazadaOrderMapper.insert(order);
        // 返回
        return order.getId();
    }

    @Override
    public void updateOrder(OrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        LazadaOrderDO updateObj = BeanUtils.toBean(updateReqVO, LazadaOrderDO.class);
        lazadaOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        lazadaOrderMapper.deleteById(id);
    }

    private void validateOrderExists(Long id) {
//        if (orderMapper.selectById(id) == null) {
//            throw exception(ORDER_NOT_EXISTS);
//        }
    }

    @Override
    public LazadaOrderDO getOrder(Long id) {
        return lazadaOrderMapper.selectById(id);
    }

    @Override
    public PageResult<LazadaOrderDO> getOrderPage(OrderPageReqVO reqVO) {
        LambdaQueryWrapperX<LazadaOrderDO> wrapperX = new LambdaQueryWrapperX<LazadaOrderDO>()
                .eqIfPresent(LazadaOrderDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaOrderDO::getTitle, reqVO.getTitle())
                .eqIfPresent(LazadaOrderDO::getOwner, reqVO.getOwner())
                .eqIfPresent(LazadaOrderDO::getPrice, reqVO.getPrice())
                .eqIfPresent(LazadaOrderDO::getBank, reqVO.getBank())
//                .eqIfPresent(LazadaOrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaOrderDO::getStatusChinese, reqVO.getStatusChinese())
                .eqIfPresent(LazadaOrderDO::getChanel, reqVO.getChanel())
                .eqIfPresent(LazadaOrderDO::getOrderNumber, reqVO.getOrderNumber())
                .betweenIfPresent(LazadaOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaOrderDO::getPrintFlag, reqVO.getPrintFlag())
                .eqIfPresent(LazadaOrderDO::getReason, reqVO.getReason())
                .eqIfPresent(LazadaOrderDO::getRefundAmount, reqVO.getRefundAmount())
                .eqIfPresent(LazadaOrderDO::getCompensationAmount, reqVO.getCompensationAmount())
                .eqIfPresent(LazadaOrderDO::getRefundType, reqVO.getRefundType())
                .eqIfPresent(LazadaOrderDO::getFlag, reqVO.getFlag())
                .eqIfPresent(LazadaOrderDO::getLogistics, reqVO.getLogistics())
                .eqIfPresent(LazadaOrderDO::getProductImg, reqVO.getProductImg())
                .eqIfPresent(LazadaOrderDO::getSpecifications, reqVO.getSpecifications())
                .orderByDesc(LazadaOrderDO::getId);
        if (!ObjectUtils.isEmpty(reqVO.getStatus())){
            wrapperX.in(LazadaOrderDO::getStatus,reqVO.getStatus().split(","));
        }
        PageParam param=new PageParam();
        param.setPageNo(reqVO.getPageNo());
        param.setPageSize(reqVO.getPageSize());
        return lazadaOrderMapper.selectPage(param,wrapperX);
    }

}