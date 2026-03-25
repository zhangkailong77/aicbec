package com.srwasu.module.aliexpress.service.coupon;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponGoodsRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-优惠券-商品关联 Service 接口
 *
 * @author BOOT源码
 */
public interface CouponGoodsRefService {

    /**
     * 创建速卖通-优惠券-商品关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCouponGoodsRef(@Valid CouponGoodsRefSaveReqVO createReqVO);

    /**
     * 更新速卖通-优惠券-商品关联
     *
     * @param updateReqVO 更新信息
     */
    void updateCouponGoodsRef(@Valid CouponGoodsRefSaveReqVO updateReqVO);

    /**
     * 删除速卖通-优惠券-商品关联
     *
     * @param id 编号
     */
    void deleteCouponGoodsRef(Long id);

    /**
     * 获得速卖通-优惠券-商品关联
     *
     * @param id 编号
     * @return 速卖通-优惠券-商品关联
     */
    CouponGoodsRefDO getCouponGoodsRef(Long id);

    /**
     * 获得速卖通-优惠券-商品关联分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-优惠券-商品关联分页
     */
    PageResult<CouponGoodsRefDO> getCouponGoodsRefPage(CouponGoodsRefPageReqVO pageReqVO);

}