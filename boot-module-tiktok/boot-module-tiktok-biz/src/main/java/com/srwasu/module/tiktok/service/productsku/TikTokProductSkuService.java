package com.srwasu.module.tiktok.service.productsku;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productsku.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productsku.TikTokProductSkuDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * 商品SKU Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductSkuService {

    /**
     * 创建商品SKU
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductSku(@Valid TikTokProductSkuSaveReqVO createReqVO);

    /**
     * 更新商品SKU
     *
     * @param updateReqVO 更新信息
     */
    void updateProductSku(@Valid TikTokProductSkuSaveReqVO updateReqVO);

    /**
     * 删除商品SKU
     *
     * @param id 编号
     */
    void deleteProductSku(Long id);

    /**
     * 获得商品SKU
     *
     * @param id 编号
     * @return 商品SKU
     */
    TikTokProductSkuDO getProductSku(Long id);

    /**
     * 获得商品SKU分页
     *
     * @param pageReqVO 分页查询
     * @return 商品SKU分页
     */
    PageResult<TikTokProductSkuDO> getProductSkuPage(TikTokProductSkuPageReqVO pageReqVO);
    /**
     * 获得商品SKU
     *
     * @param pageReqVO 分页查询
     * @return 商品SKU分页
     */
    PageResult<TikTokProductSkuRespVO> queryProdectSkuPage(TikTokProductSkuPageReqVO pageReqVO);
    /**
     * 通过ID修改对应商品SKU库存
     *
     * @param skuId stock
     * @return Boolean
     */
    Boolean updateStockById(String skuId, Integer stock);
}