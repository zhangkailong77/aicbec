package com.srwasu.module.aliexpress.service.coupon;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.BuyerInfoRespVO;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-店铺优惠券 Service 接口
 *
 * @author BOOT源码
 */
public interface CouponService {

    /**
     * 创建速卖通-店铺优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCoupon(@Valid CouponSaveReqVO createReqVO);

    /**
     * 更新速卖通-店铺优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateCoupon(@Valid CouponSaveReqVO updateReqVO);

    /**
     * 删除速卖通-店铺优惠券
     *
     * @param id 编号
     */
    void deleteCoupon(Long id);

    /**
     * 获得速卖通-店铺优惠券
     *
     * @param id 编号
     * @return 速卖通-店铺优惠券
     */
    CouponDO getCoupon(Long id);

    /**
     * 获得速卖通-店铺优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-店铺优惠券分页
     */
    PageResult<CouponDO> getCouponPage(CouponPageReqVO pageReqVO);

    PageResult<CouponGoodsRefRespVO> getCouponGoods(CouponPageReqVO pageReqVO);

    PageResult<BuyerInfoRespVO> getCouponUsers(CouponPageReqVO pageReqVO);
}