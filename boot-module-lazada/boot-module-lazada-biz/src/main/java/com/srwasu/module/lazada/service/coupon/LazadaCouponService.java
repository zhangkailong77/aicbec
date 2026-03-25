package com.srwasu.module.lazada.service.coupon;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.coupon.vo.*;
import com.srwasu.module.lazada.dal.dataobject.coupon.LazadaCouponDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada优惠券 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaCouponService {

    /**
     * 创建lazada优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCoupon(@Valid CouponSaveReqVO createReqVO);

    /**
     * 更新lazada优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateCoupon(@Valid CouponSaveReqVO updateReqVO);

    /**
     * 删除lazada优惠券
     *
     * @param id 编号
     */
    void deleteCoupon(Long id);

    /**
     * 获得lazada优惠券
     *
     * @param id 编号
     * @return lazada优惠券
     */
    LazadaCouponDO getCoupon(Long id);

    /**
     * 获得lazada优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return lazada优惠券分页
     */
    PageResult<LazadaCouponDO> getCouponPage(CouponPageReqVO pageReqVO);

}