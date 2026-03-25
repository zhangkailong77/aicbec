package com.srwasu.module.aliexpress.dal.mysql.coupon;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;

/**
 * 速卖通-店铺优惠券 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CouponMapper extends BaseMapperX<CouponDO> {

    default PageResult<CouponDO> selectPage(CouponPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CouponDO>()
                .eqIfPresent(CouponDO::getCreator,reqVO.getCreator())
                .eqIfPresent(CouponDO::getTeamId,reqVO.getTeamId())
                .likeIfPresent(CouponDO::getName, reqVO.getName())
                .eqIfPresent(CouponDO::getType, reqVO.getType())
                .eqIfPresent(CouponDO::getUseRange, reqVO.getUseRange())
                // 开始时间大于等于 并且结束时间小于等于
                .geIfPresent(CouponDO::getActiveBeginTime, reqVO.getActiveBeginTime())
                .leIfPresent(CouponDO::getActiveBeginTime, reqVO.getActiveEndTime())
                .eqIfPresent(CouponDO::getReceiveCondition, reqVO.getReceiveCondition())
                .eqIfPresent(CouponDO::getQuota, reqVO.getQuota())
                .eqIfPresent(CouponDO::getAstrict, reqVO.getAstrict())
                .eqIfPresent(CouponDO::getTotal, reqVO.getTotal())
                .eqIfPresent(CouponDO::getUseConditionType, reqVO.getUseConditionType())
                .eqIfPresent(CouponDO::getOrderAmount, reqVO.getOrderAmount())
                .eqIfPresent(CouponDO::getUseTimeType, reqVO.getUseTimeType())
                .eqIfPresent(CouponDO::getUseDays, reqVO.getUseDays())
                .betweenIfPresent(CouponDO::getValidBeginTime, reqVO.getValidBeginTime())
                .betweenIfPresent(CouponDO::getValidEndTime, reqVO.getValidEndTime())
                .geIfPresent(CouponDO::getCreateTime, reqVO.getStartTime())
                .likeIfPresent(CouponDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CouponDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CouponDO::getId));
    }

}