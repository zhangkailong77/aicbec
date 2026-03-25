package com.srwasu.module.amazon.dal.mysql.orders;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.orders.vo.OrdersPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.orders.OrdersDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物流订单 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface OrdersMapper extends BaseMapperX<OrdersDO> {

    default PageResult<OrdersDO> selectPage(OrdersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrdersDO>()
                .eqIfPresent(OrdersDO::getOrderNumber, reqVO.getOrderNumber())
                .eqIfPresent(OrdersDO::getLogisticsType, reqVO.getLogisticsType())
                .eqIfPresent(OrdersDO::getOriginCountry, reqVO.getOriginCountry())
                .eqIfPresent(OrdersDO::getOriginProvince, reqVO.getOriginProvince())
                .eqIfPresent(OrdersDO::getOriginCity, reqVO.getOriginCity())
                .eqIfPresent(OrdersDO::getOriginAddress, reqVO.getOriginAddress())
                .eqIfPresent(OrdersDO::getOriginAddress2, reqVO.getOriginAddress2())
                .eqIfPresent(OrdersDO::getPackType, reqVO.getPackType())
                .eqIfPresent(OrdersDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(OrdersDO::getDestinationCountry, reqVO.getDestinationCountry())
                .eqIfPresent(OrdersDO::getDestinationProvince, reqVO.getDestinationProvince())
                .eqIfPresent(OrdersDO::getDestinationCity, reqVO.getDestinationCity())
                .eqIfPresent(OrdersDO::getDestinationAddress, reqVO.getDestinationAddress())
                .eqIfPresent(OrdersDO::getOrderPlacer, reqVO.getOrderPlacer())
                .eqIfPresent(OrdersDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(OrdersDO::getAuditStatus, reqVO.getAuditStatus())
                .betweenIfPresent(OrdersDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OrdersDO::getWarehouseId, reqVO.getWarehouseId())
                .eqIfPresent(OrdersDO::getIsLive, reqVO.getIsLive())
                .orderByDesc(OrdersDO::getId));
    }

}
