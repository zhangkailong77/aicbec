package com.srwasu.module.lazada.dal.mysql.other;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import com.srwasu.module.lazada.dal.dataobject.otherCoupon.LazadaOtherCouponDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.coupon.vo.*;

/**
 * lazada优惠券 Mapper
 */
@Mapper
public interface LazadaOtherCouponMapper extends BaseMapperX<LazadaOtherCouponDO> {



}
