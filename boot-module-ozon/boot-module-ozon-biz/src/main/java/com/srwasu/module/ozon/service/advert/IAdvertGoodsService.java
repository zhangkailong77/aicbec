package com.srwasu.module.ozon.service.advert;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.dal.dataobject.advert.AdvertGoodsDO;
import com.srwasu.module.ozon.dal.dataobject.product.ProductDO;

import java.util.List;

/**
 * <p>
 * ozon广告关联商品表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IAdvertGoodsService extends IService<AdvertGoodsDO> {

    /**
     * 添加商品到广告活动
     *
     * @param advertId 广告活动ID
     * @param productIds 商品ID列表
     */
    void addProductsToAdvert(Long advertId, List<Long> productIds);

    /**
     * 获取广告关联的商品列表
     *
     * @param advertId 广告活动ID
     * @return 返回商品列表
     */
    List<ProductDO> getProductsByAdvertId(Long advertId);
}
