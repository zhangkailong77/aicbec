package com.srwasu.module.amazon.dal.mysql.coupons;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.coupons.CouponsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 优惠券 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CouponsMapper extends BaseMapperX<CouponsDO> {

    default PageResult<CouponsDO> selectPage(CouponsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CouponsDO>()
                .likeIfPresent(CouponsDO::getName, reqVO.getName())
                .eqIfPresent(CouponsDO::getDiscountType, reqVO.getDiscountType())
                .eqIfPresent(CouponsDO::getCashDiscount, reqVO.getCashDiscount())
                .eqIfPresent(CouponsDO::getPercentDiscount, reqVO.getPercentDiscount())
                .eqIfPresent(CouponsDO::getDiscountCondition, reqVO.getDiscountCondition())
                .eqIfPresent(CouponsDO::getBudget, reqVO.getBudget())
                .eqIfPresent(CouponsDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(CouponsDO::getKeyword, reqVO.getKeyword())
                .eqIfPresent(CouponsDO::getCouponGroup, reqVO.getCouponGroup())
                .betweenIfPresent(CouponsDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(CouponsDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(CouponsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CouponsDO::getId));
    }

}
