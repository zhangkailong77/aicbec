package com.srwasu.module.tiktok.dal.mysql.activity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityPageReqVO;
import com.srwasu.module.tiktok.dal.dataobject.activity.TiktokActivityDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * tiktok促销活动 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface TiktokActivityMapper extends BaseMapperX<TiktokActivityDO> {

    default PageResult<TiktokActivityDO> selectPage(ActivityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TiktokActivityDO>()
                .eqIfPresent(TiktokActivityDO::getType, reqVO.getType())
                .likeIfPresent(TiktokActivityDO::getName, reqVO.getName())
                .betweenIfPresent(TiktokActivityDO::getBeginTime, reqVO.getBeginTime())
                .betweenIfPresent(TiktokActivityDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(TiktokActivityDO::getDiscountType, reqVO.getDiscountType())
                .eqIfPresent(TiktokActivityDO::getDiscountSmartDiscount, reqVO.getDiscountSmartDiscount())
                .eqIfPresent(TiktokActivityDO::getSanDisplayChannel, reqVO.getSanDisplayChannel())
                .eqIfPresent(TiktokActivityDO::getSanPromotionType, reqVO.getSanPromotionType())
                .betweenIfPresent(TiktokActivityDO::getSanDurationTime, reqVO.getSanDurationTime())
                .eqIfPresent(TiktokActivityDO::getBuyTier1, reqVO.getBuyTier1())
                .eqIfPresent(TiktokActivityDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(TiktokActivityDO::getBuyTier2, reqVO.getBuyTier2())
                .eqIfPresent(TiktokActivityDO::getUseLimit, reqVO.getUseLimit())
                .eqIfPresent(TiktokActivityDO::getBuyBudget, reqVO.getBuyBudget())
                .eqIfPresent(TiktokActivityDO::getShippingPromotionType, reqVO.getShippingPromotionType())
                .eqIfPresent(TiktokActivityDO::getShippingType, reqVO.getShippingType())
                .eqIfPresent(TiktokActivityDO::getShippingAreas, reqVO.getShippingAreas())
                .eqIfPresent(TiktokActivityDO::getShippingDiscountType, reqVO.getShippingDiscountType())
                .eqIfPresent(TiktokActivityDO::getShippingDiscounts, reqVO.getShippingDiscounts())
                .eqIfPresent(TiktokActivityDO::getShippingCriteria, reqVO.getShippingCriteria())
                .eqIfPresent(TiktokActivityDO::getShippingMinMoney, reqVO.getShippingMinMoney())
                .eqIfPresent(TiktokActivityDO::getShippingMinCount, reqVO.getShippingMinCount())
                .eqIfPresent(TiktokActivityDO::getAppliesTo, reqVO.getAppliesTo())
                .eqIfPresent(TiktokActivityDO::getVoucherType, reqVO.getVoucherType())
                .eqIfPresent(TiktokActivityDO::getVoucherInType, reqVO.getVoucherInType())
                .eqIfPresent(TiktokActivityDO::getVoucherChannelType, reqVO.getVoucherChannelType())
                .eqIfPresent(TiktokActivityDO::getVoucherValidityPeriod, reqVO.getVoucherValidityPeriod())
                .betweenIfPresent(TiktokActivityDO::getVoucherStartTime, reqVO.getVoucherStartTime())
                .betweenIfPresent(TiktokActivityDO::getVoucherEndTime, reqVO.getVoucherEndTime())
                .eqIfPresent(TiktokActivityDO::getVoucherCreator, reqVO.getVoucherCreator())
                .eqIfPresent(TiktokActivityDO::getVoucherMaxCount, reqVO.getVoucherMaxCount())
                .betweenIfPresent(TiktokActivityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TiktokActivityDO::getId));
    }

}