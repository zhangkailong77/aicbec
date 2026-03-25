package com.srwasu.module.lazada.dal.mysql.fancoupon;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.fancoupon.LazadaFanCouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.fancoupon.vo.FanCouponPageReqVO;

/**
 * 店铺粉丝券 Mapper
 */
@Mapper
public interface LazadaFanCouponMapper extends BaseMapperX<LazadaFanCouponDO> {

    default PageResult<LazadaFanCouponDO> selectPage(FanCouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaFanCouponDO>()
                .eqIfPresent(LazadaFanCouponDO::getSId, reqVO.getSId())
                .likeIfPresent(LazadaFanCouponDO::getName, reqVO.getName())
                .betweenIfPresent(LazadaFanCouponDO::getUseBeginTime,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[0] : null,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[1] : null)
                .betweenIfPresent(LazadaFanCouponDO::getUseEndTime,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[0] : null,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[1] : null)
                .eqIfPresent(LazadaFanCouponDO::getApply, reqVO.getApply())
                .eqIfPresent(LazadaFanCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaFanCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaFanCouponDO::getMaxDiscount, reqVO.getMaxDiscount())
                .eqIfPresent(LazadaFanCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaFanCouponDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LazadaFanCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaFanCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaFanCouponDO::getEarlyTime, reqVO.getEarlyTime()));
    }
}
