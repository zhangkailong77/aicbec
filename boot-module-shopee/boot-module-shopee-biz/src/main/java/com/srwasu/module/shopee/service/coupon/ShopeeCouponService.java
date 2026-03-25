package com.srwasu.module.shopee.service.coupon;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.coupon.vo.*;
import com.srwasu.module.shopee.dal.dataobject.coupon.ShopeeCouponDO;
import com.srwasu.framework.common.pojo.PageResult;
import java.util.List;

/**
 * 优惠券 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeCouponService {

    /**
     * 创建优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCoupon(@Valid CouponSaveReqVO createReqVO);

    /**
     * 更新优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateCoupon(@Valid CouponSaveReqVO updateReqVO);

    /**
     * 删除优惠券
     *
     * @param id 编号
     */
    void deleteCoupon(Long id);

    /**
     * 获得优惠券
     *
     * @param id 编号
     * @return 优惠券
     */
    ShopeeCouponDO getCoupon(Long id);

    /**
     * 获得优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return 优惠券分页
     */
    PageResult<ShopeeCouponDO> getCouponPage(CouponPageReqVO pageReqVO);

    List<ShopeeCouponDO> getShopeeCoupon();

    ShopeeCouponDO getShopeeCouponByType(int i,long sid);
}