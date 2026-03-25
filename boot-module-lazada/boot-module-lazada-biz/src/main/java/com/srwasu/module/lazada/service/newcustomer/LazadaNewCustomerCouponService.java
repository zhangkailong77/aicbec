package com.srwasu.module.lazada.service.newcustomer;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.NewCustomerCouponSaveReqVO;
import com.srwasu.module.lazada.controller.admin.newcustomer.vo.NewCustomerCouponPageReqVO;
import com.srwasu.module.lazada.dal.dataobject.newcustomer.LazadaNewCustomerCouponDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada新客优惠券 Service 接口
 */
public interface LazadaNewCustomerCouponService {

    /**
     * 创建lazada新客优惠券
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createNewCustomerCoupon(@Valid NewCustomerCouponSaveReqVO createReqVO);

    /**
     * 更新lazada新客优惠券
     *
     * @param updateReqVO 更新信息
     */
    void updateNewCustomerCoupon(@Valid NewCustomerCouponSaveReqVO updateReqVO);

    /**
     * 删除lazada新客优惠券
     *
     * @param id 编号
     */
    void deleteNewCustomerCoupon(Long id);

    /**
     * 获得lazada新客优惠券
     *
     * @param id 编号
     * @return lazada新客优惠券
     */
    LazadaNewCustomerCouponDO getNewCustomerCoupon(Long id);

    /**
     * 获得lazada新客优惠券分页
     *
     * @param pageReqVO 分页查询
     * @return lazada新客优惠券分页
     */
    PageResult<LazadaNewCustomerCouponDO> getNewCustomerCouponPage(NewCustomerCouponPageReqVO pageReqVO);
    /**
     * 修改lazada新客优惠券状态
     *
     * @param id 优惠卷id
     */
    void toggleNewCustomerCouponStatus(Long id);
}
