package com.srwasu.module.lazada.dal.mysql.freeshipping;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingPageReqVO;
import com.srwasu.module.lazada.dal.dataobject.LazadaFreeShipping.LazadaFreeShippingDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * lazada包邮活动 Mapper
 */
@Mapper
public interface LazadaFreeShippingMapper extends BaseMapperX<LazadaFreeShippingDO> {

    default PageResult<LazadaFreeShippingDO> selectPage(FreeShippingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaFreeShippingDO>()
                .eqIfPresent(LazadaFreeShippingDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaFreeShippingDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaFreeShippingDO::getUseBeginTime, reqVO.getUseBeginTime())
                .betweenIfPresent(LazadaFreeShippingDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(LazadaFreeShippingDO::getBudgetType, reqVO.getBudgetType())
                .eqIfPresent(LazadaFreeShippingDO::getSubsidyType, reqVO.getSubsidyType())
                .eqIfPresent(LazadaFreeShippingDO::getThresholdType, reqVO.getThresholdType())
                .eqIfPresent(LazadaFreeShippingDO::getApplicableRange, reqVO.getApplicableRange())
                .eqIfPresent(LazadaFreeShippingDO::getDeliveryMethod, reqVO.getDeliveryMethod())
                .eqIfPresent(LazadaFreeShippingDO::getArea, reqVO.getArea())
                .orderByDesc(LazadaFreeShippingDO::getCreateTime));
    }
}
