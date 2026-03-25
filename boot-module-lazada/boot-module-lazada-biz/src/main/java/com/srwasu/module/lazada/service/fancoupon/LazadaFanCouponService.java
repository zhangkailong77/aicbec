package com.srwasu.module.lazada.service.fancoupon;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.fancoupon.vo.FanCouponPageReqVO;
import com.srwasu.module.lazada.controller.admin.fancoupon.vo.FanCouponSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.fancoupon.LazadaFanCouponDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada粉丝优惠券 Service 接口
 */
public interface LazadaFanCouponService {

    /**
     * 创建lazada粉丝优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFanCoupon(@Valid FanCouponSaveReqVO createReqVO);

    /**
     * 更新lazada粉丝优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateFanCoupon(@Valid FanCouponSaveReqVO updateReqVO);

    /**
     * 删除lazada粉丝优惠券
     *
     * @param id 编号
     */
    void deleteFanCoupon(Long id);

    /**
     * 获得lazada粉丝优惠券
     *
     * @param id 编号
     * @return lazada粉丝优惠券
     */
    LazadaFanCouponDO getFanCoupon(Long id);

    /**
     * 获得lazada粉丝优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return lazada粉丝优惠券分页
     */
    PageResult<LazadaFanCouponDO> getFanCouponPage(FanCouponPageReqVO pageReqVO);

    /**
     * 修改lazada粉丝优惠券状态
     *
     * @param id 优惠卷id
     */
    void toggleFanCouponStatus(Long id);

}
