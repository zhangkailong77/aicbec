package com.srwasu.module.lazada.dal.mysql.coupon;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.coupon.vo.*;

/**
 * lazada优惠券 Mapper
 */
@Mapper
public interface LazadaCouponMapper extends BaseMapperX<LazadaCouponDO> {

    default PageResult<LazadaCouponDO> selectPage(CouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaCouponDO>()
                .eqIfPresent(LazadaCouponDO::getSId, reqVO.getSId())
                .eqIfPresent(LazadaCouponDO::getType, reqVO.getType())
                .likeIfPresent(LazadaCouponDO::getName, reqVO.getName())
                .eqIfPresent(LazadaCouponDO::getCode, reqVO.getCode())
                .betweenIfPresent(LazadaCouponDO::getUseBeginTime,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[0] : null,
                        reqVO.getUseBeginTime() != null && reqVO.getUseBeginTime().length == 2
                                ? reqVO.getUseBeginTime()[1] : null)
                .betweenIfPresent(LazadaCouponDO::getUseEndTime,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[0] : null,
                        reqVO.getUseEndTime() != null && reqVO.getUseEndTime().length == 2
                                ? reqVO.getUseEndTime()[1] : null)
                .eqIfPresent(LazadaCouponDO::getRewardType, reqVO.getRewardType())
                .eqIfPresent(LazadaCouponDO::getReward, reqVO.getReward())
                .eqIfPresent(LazadaCouponDO::getRewardMoney, reqVO.getRewardMoney())
                .eqIfPresent(LazadaCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(LazadaCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(LazadaCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(LazadaCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(LazadaCouponDO::getShowType, reqVO.getShowType())
                .eqIfPresent(LazadaCouponDO::getCouponGoodsIds, reqVO.getCouponGoodsIds())
                .eqIfPresent(LazadaCouponDO::getShopParam, reqVO.getShopParam())
                .eqIfPresent(LazadaCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(LazadaCouponDO::getEarlyTime,
                        reqVO.getEarlyTime() != null && reqVO.getEarlyTime().length == 2
                                ? reqVO.getEarlyTime()[0] : null,
                        reqVO.getEarlyTime() != null && reqVO.getEarlyTime().length == 2
                                ? reqVO.getEarlyTime()[1] : null)
                .betweenIfPresent(LazadaCouponDO::getCreateTime,
                        reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2
                                ? reqVO.getCreateTime()[0] : null,
                        reqVO.getCreateTime() != null && reqVO.getCreateTime().length == 2
                                ? reqVO.getCreateTime()[1] : null)
                .orderByDesc(LazadaCouponDO::getId));
    }

}
