package com.srwasu.module.b2b.dal.mysql.order;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.order.OrderDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.order.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * b2b-交易订单 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface OrderMapper extends BaseMapperX<OrderDO> {

    default PageResult<OrderDO> selectPage(OrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrderDO>()
                .eqIfPresent(OrderDO::getSellInfo, reqVO.getSellInfo())
                .eqIfPresent(OrderDO::getProductId, reqVO.getProductId())
                .eqIfPresent(OrderDO::getOrderMoney, reqVO.getOrderMoney())
                .eqIfPresent(OrderDO::getTransFlag, reqVO.getTransFlag())
                .eqIfPresent(OrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(OrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(OrderDO::getCreator, reqVO.getCreator())
                .orderByDesc(OrderDO::getId));
    }

    @Select("select COUNT(*) as count,status  from b2b_order where deleted = 0 and creator= #{userId,jdbcType=BIGINT} GROUP BY status")
    List<Map<String, Object>> culOrderCount(@Param("userId") Long userId);
    @Select("select COUNT(*) as count,status  from b2b_order where deleted = 0  GROUP BY status")

    List<Map<String, Object>> culCount();
}