package com.srwasu.module.amazon.service.coupons;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsPageReqVO;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsRespVO;
import com.srwasu.module.amazon.controller.admin.coupons.vo.CouponsSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.coupons.CouponsDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 优惠券 Service 接口
 *
 * @author BOOT源码
 */
public interface CouponsService {

    /**
     * 获取优惠券分数
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer getCS(Integer sellerId, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 创建优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    CouponsRespVO createCoupons(@Valid CouponsSaveReqVO createReqVO);

    /**
     * 更新优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateCoupons(@Valid CouponsSaveReqVO updateReqVO);

    /**
     * 删除优惠券
     *
     * @param id 编号
     */
    void deleteCoupons(Integer id);
    void deleteIds(Integer[] id);

    /**
     * 获得优惠券
     *
     * @param id 编号
     * @return 优惠券
     */
    CouponsRespVO getCoupons(Integer id);

    /**
     * 获得优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return 优惠券分页
     */
    PageResult<CouponsDO> getCouponsPage(CouponsPageReqVO pageReqVO);

}
