package com.srwasu.module.lazada.service.freeshipping;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingPageReqVO;
import com.srwasu.module.lazada.controller.admin.freeshipping.vo.FreeShippingSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.LazadaFreeShipping.LazadaFreeShippingDO;

import javax.validation.Valid;

/**
 * lazada包邮活动 Service 接口
 */
public interface LazadaFreeShippingService {

    /**
     * 创建lazada包邮活动
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFreeShipping(@Valid FreeShippingSaveReqVO createReqVO);

    /**
     * 更新lazada包邮活动
     *
     * @param updateReqVO 更新信息
     */
    void updateFreeShipping(@Valid FreeShippingSaveReqVO updateReqVO);

    /**
     * 删除lazada包邮活动
     *
     * @param id 编号
     */
    void deleteFreeShipping(Long id);

    /**
     * 获得lazada包邮活动
     *
     * @param id 编号
     * @return lazada包邮活动
     */
    LazadaFreeShippingDO getFreeShipping(Long id);

    /**
     * 获得lazada包邮活动分页
     *
     * @param pageReqVO 分页查询
     * @return lazada包邮活动分页
     */
    PageResult<LazadaFreeShippingDO> getFreeShippingPage(FreeShippingPageReqVO pageReqVO);
    /**
     * 修改lazada包邮活动状态
     *
     * @param id 活动id
     */
    void toggleFanCouponStatus(Long id);
}
