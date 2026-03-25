package com.srwasu.module.aliexpress.dal.mysql.order;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.order.AliexprssOrderDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.order.vo.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

/**
 * 速卖通-订单 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AliexprssOrderMapper extends BaseMapperX<AliexprssOrderDO> {

    default PageResult<AliexprssOrderDO> selectPage(OrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AliexprssOrderDO>()
                .eqIfPresent(AliexprssOrderDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(AliexprssOrderDO::getNum, reqVO.getNum())
                .eqIfPresent(AliexprssOrderDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(AliexprssOrderDO::getAmountPrice, reqVO.getAmountPrice())
                .eqIfPresent(AliexprssOrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AliexprssOrderDO::getFreightPrice, reqVO.getFreightPrice())
                .eqIfPresent(AliexprssOrderDO::getDiscountedPrice, reqVO.getDiscountedPrice())
                .eqIfPresent(AliexprssOrderDO::getActualPrice, reqVO.getActualPrice())
                .likeIfPresent(AliexprssOrderDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(AliexprssOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AliexprssOrderDO::getId));
    }

    Page<OrderRespVO> listPage(IPage page,@Param("dto") OrderPageReqVO pageReqVO);

    OrderRespVO getOrderDetailById(@Param("id") String id);
}