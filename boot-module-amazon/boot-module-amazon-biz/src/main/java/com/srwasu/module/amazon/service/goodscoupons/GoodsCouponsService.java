package com.srwasu.module.amazon.service.goodscoupons;

import java.util.*;
import javax.validation.Valid;

import com.srwasu.module.amazon.controller.admin.goodscoupons.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodscoupons.GoodsCouponsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 优惠券_商品关联 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsCouponsService {

    /**
     * 创建优惠券_商品关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createGoodsCoupons(@Valid GoodsCouponsSaveReqVO createReqVO);

    /**
     * 更新优惠券_商品关联
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsCoupons(@Valid GoodsCouponsSaveReqVO updateReqVO);

    /**
     * 删除优惠券_商品关联
     *
     * @param id 编号
     */
    void deleteGoodsCoupons(Integer id);

    /**
     * 获得优惠券_商品关联
     *
     * @param id 编号
     * @return 优惠券_商品关联
     */
    GoodsCouponsDO getGoodsCoupons(Integer id);

    /**
     * 获得优惠券_商品关联分页
     *
     * @param pageReqVO 分页查询
     * @return 优惠券_商品关联分页
     */
    PageResult<GoodsCouponsDO> getGoodsCouponsPage(GoodsCouponsPageReqVO pageReqVO);

}
