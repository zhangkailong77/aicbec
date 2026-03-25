package com.srwasu.module.lazada.service.othercoupon;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.coupon.vo.*;
import com.srwasu.module.lazada.controller.admin.othercoupon.vo.*;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada优惠券 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaOtherCouponService {

    /**
     * 创建lazada优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCoupon(@Valid OtherCouponSaveReqVO createReqVO);


}