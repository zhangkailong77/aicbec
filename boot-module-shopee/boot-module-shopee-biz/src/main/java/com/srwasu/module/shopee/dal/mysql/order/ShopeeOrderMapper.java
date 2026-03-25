package com.srwasu.module.shopee.dal.mysql.order;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.order.ShopeeOrderDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.order.vo.*;

/**
 * shopee-订单 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ShopeeOrderMapper extends BaseMapperX<ShopeeOrderDO> {

    default PageResult<ShopeeOrderDO> selectPage(OrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopeeOrderDO>()
                .eqIfPresent(ShopeeOrderDO::getSId, reqVO.getSId())
                .eqIfPresent(ShopeeOrderDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ShopeeOrderDO::getOwner, reqVO.getOwner())
                .eqIfPresent(ShopeeOrderDO::getPrice, reqVO.getPrice())
                .eqIfPresent(ShopeeOrderDO::getBank, reqVO.getBank())
                .eqIfPresent(ShopeeOrderDO::getStatus, reqVO.getStatus())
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
                .orderByDesc(ShopeeOrderDO::getId));
    }

}