package com.srwasu.module.shopee.dal.mysql.coupon;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.coupon.ShopeeCouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.coupon.vo.*;

/**
 * 优惠券 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ShopeeCouponMapper extends BaseMapperX<ShopeeCouponDO> {

    default PageResult<ShopeeCouponDO> selectPage(CouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopeeCouponDO>()
                .eqIfPresent(ShopeeCouponDO::getSId, reqVO.getSId())
                .eqIfPresent(ShopeeCouponDO::getType, reqVO.getType())
                .likeIfPresent(ShopeeCouponDO::getName, reqVO.getName())
                .eqIfPresent(ShopeeCouponDO::getCode, reqVO.getCode())
                .betweenIfPresent(ShopeeCouponDO::getUseBeginTime, reqVO.getUseBeginTime())
                .betweenIfPresent(ShopeeCouponDO::getUseEndTime, reqVO.getUseEndTime())
                .eqIfPresent(ShopeeCouponDO::getRewardType, reqVO.getRewardType())
                .eqIfPresent(ShopeeCouponDO::getReward, reqVO.getReward())
                .eqIfPresent(ShopeeCouponDO::getRewardMoney, reqVO.getRewardMoney())
                .eqIfPresent(ShopeeCouponDO::getLimitMax, reqVO.getLimitMax())
                .eqIfPresent(ShopeeCouponDO::getLimitMin, reqVO.getLimitMin())
                .eqIfPresent(ShopeeCouponDO::getCount, reqVO.getCount())
                .eqIfPresent(ShopeeCouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(ShopeeCouponDO::getShowType, reqVO.getShowType())
                .eqIfPresent(ShopeeCouponDO::getCouponGoodsIds, reqVO.getCouponGoodsIds())
                .eqIfPresent(ShopeeCouponDO::getShopParam, reqVO.getShopParam())
                .eqIfPresent(ShopeeCouponDO::getEarlyFlag, reqVO.getEarlyFlag())
                .betweenIfPresent(ShopeeCouponDO::getEarlyTime, reqVO.getEarlyTime())
                .orderByDesc(ShopeeCouponDO::getCreateTime));
    }


}