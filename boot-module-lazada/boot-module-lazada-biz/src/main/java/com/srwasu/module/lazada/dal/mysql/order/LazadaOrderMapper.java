package com.srwasu.module.lazada.dal.mysql.order;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.order.LazadaOrderDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.order.vo.*;

/**
 * lazada-订单 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaOrderMapper extends BaseMapperX<LazadaOrderDO> {

    default PageResult<LazadaOrderDO> selectPage(OrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaOrderDO>()
                .eqIfPresent(LazadaOrderDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaOrderDO::getTitle, reqVO.getTitle())
                .eqIfPresent(LazadaOrderDO::getOwner, reqVO.getOwner())
                .eqIfPresent(LazadaOrderDO::getPrice, reqVO.getPrice())
                .eqIfPresent(LazadaOrderDO::getBank, reqVO.getBank())
                .eqIfPresent(LazadaOrderDO::getStatus, reqVO.getStatus())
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
                .orderByDesc(LazadaOrderDO::getId));
    }

}