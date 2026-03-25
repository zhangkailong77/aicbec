package com.srwasu.module.ozon.service.detail;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IProductDetailService extends IService<ProductDetailDO> {

    /**
     * 通过商品id获取第一张图片的url
     * @param productId
     * @return
     */
    String getFirstImageUrlByProductId(Long productId);

}
