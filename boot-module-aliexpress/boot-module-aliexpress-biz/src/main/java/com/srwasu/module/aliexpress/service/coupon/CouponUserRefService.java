package com.srwasu.module.aliexpress.service.coupon;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.coupon.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.coupon.CouponUserRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-优惠券-定向用户关联 Service 接口
 *
 * @author BOOT源码
 */
public interface CouponUserRefService {

    /**
     * 创建速卖通-优惠券-定向用户关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCouponUserRef(@Valid CouponUserRefSaveReqVO createReqVO);

    /**
     * 更新速卖通-优惠券-定向用户关联
     *
     * @param updateReqVO 更新信息
     */
    void updateCouponUserRef(@Valid CouponUserRefSaveReqVO updateReqVO);

    /**
     * 删除速卖通-优惠券-定向用户关联
     *
     * @param id 编号
     */
    void deleteCouponUserRef(Long id);

    /**
     * 获得速卖通-优惠券-定向用户关联
     *
     * @param id 编号
     * @return 速卖通-优惠券-定向用户关联
     */
    CouponUserRefDO getCouponUserRef(Long id);

    /**
     * 获得速卖通-优惠券-定向用户关联分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-优惠券-定向用户关联分页
     */
    PageResult<CouponUserRefDO> getCouponUserRefPage(CouponUserRefPageReqVO pageReqVO);

}