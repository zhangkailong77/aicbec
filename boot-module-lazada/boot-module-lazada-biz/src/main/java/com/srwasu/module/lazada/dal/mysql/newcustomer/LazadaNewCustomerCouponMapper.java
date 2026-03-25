package com.srwasu.module.lazada.dal.mysql.newcustomer;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.NewCustomerCouponPageReqVO;

/**
 * lazada新客优惠券 Mapper
 */
@Mapper
public interface LazadaNewCustomerCouponMapper extends BaseMapperX<LazadaNewCustomerCouponDO> {

    default PageResult<LazadaNewCustomerCouponDO> selectPage(NewCustomerCouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaNewCustomerCouponDO>()
                .eqIfPresent(LazadaNewCustomerCouponDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaNewCustomerCouponDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaNewCustomerCouponDO::getUseBeginTime,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[0] : null,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[1] : null)
                .betweenIfPresent(LazadaNewCustomerCouponDO::getUseEndTime,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[0] : null,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[1] : null)
                .eqIfPresent(LazadaNewCustomerCouponDO::getApply, reqVO.getApply())
                .eqIfPresent(LazadaNewCustomerCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaNewCustomerCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaNewCustomerCouponDO::getMaxDiscount, reqVO.getMaxDiscount())
                .eqIfPresent(LazadaNewCustomerCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaNewCustomerCouponDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaNewCustomerCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaNewCustomerCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaNewCustomerCouponDO::getEarlyTime, reqVO.getEarlyTime()));
    }
}
