package com.srwasu.module.lazada.service.addtocart;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.AddToCartDiscountPageReqVO;
import com.srwasu.module.lazada.controller.admin.addtocart.vo.AddToCartDiscountSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.addtocart.LazadaAddToCartDiscountDO;

import javax.validation.Valid;

/**
 * lazada加购优惠 Service 接口
 */
public interface LazadaAddToCartDiscountService {

    /**
     * 创建lazada加购优惠
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAddToCartDiscount(@Valid AddToCartDiscountSaveReqVO createReqVO);

    /**
     * 更新lazada加购优惠
     *
     * @param updateReqVO 更新信息
     */
    void updateAddToCartDiscount(@Valid AddToCartDiscountSaveReqVO updateReqVO);

    /**
     * 删除lazada加购优惠
     *
     * @param id 编号
     */
    void deleteAddToCartDiscount(Long id);

    /**
     * 获得lazada加购优惠
     *
     * @param id 编号
     * @return lazada加购优惠
     */
    LazadaAddToCartDiscountDO getAddToCartDiscount(Long id);

    /**
     * 获得lazada加购优惠分页
     *
     * @param pageReqVO 分页查询
     * @return lazada加购优惠分页
     */
    PageResult<LazadaAddToCartDiscountDO> getAddToCartDiscountPage(AddToCartDiscountPageReqVO pageReqVO);
}
