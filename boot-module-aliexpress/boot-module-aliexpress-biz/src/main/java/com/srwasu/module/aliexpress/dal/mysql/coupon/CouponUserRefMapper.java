package com.srwasu.module.aliexpress.dal.mysql.coupon;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;

/**
 * 速卖通-优惠券-定向用户关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CouponUserRefMapper extends BaseMapperX<CouponUserRefDO> {

    default PageResult<CouponUserRefDO> selectPage(CouponUserRefPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CouponUserRefDO>()
                .eqIfPresent(CouponUserRefDO::getUserId, reqVO.getUserId())
                .eqIfPresent(CouponUserRefDO::getCouponId, reqVO.getCouponId())
                .likeIfPresent(CouponUserRefDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(CouponUserRefDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CouponUserRefDO::getId));
    }

}