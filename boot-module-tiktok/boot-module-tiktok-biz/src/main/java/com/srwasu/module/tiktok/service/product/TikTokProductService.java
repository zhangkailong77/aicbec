package com.srwasu.module.tiktok.service.product;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductPageReqVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductRespVO;
import com.srwasu.module.tiktok.controller.admin.product.vo.TikTokProductSaveReqVO;
import com.srwasu.module.tiktok.dal.dataobject.product.TikTokProductDO;

import javax.validation.Valid;

/**
 * 商品 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductService {

    /**
     * 创建商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid TikTokProductSaveReqVO createReqVO);

    /**
     * 更新商品
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid TikTokProductSaveReqVO updateReqVO);

    /**
     * 删除商品
     *
     * @param id 编号
     */
    void deleteProduct(Long id);

    /**
     * 获得商品
     *
     * @param id 编号
     * @return 商品
     */
    TikTokProductRespVO getProduct(Long id);

    /**
     * 获得商品分页
     *
     * @param pageReqVO 分页查询
     * @return 商品分页
     */
    PageResult<TikTokProductDO> getProductPage(TikTokProductPageReqVO pageReqVO);

    /**
     *  通过直播作品id获取商品分页
     * @param pageReqVO
     * @return {@link PageResult}<{@link TikTokProductDO}>
     */
    PageResult<TikTokProductDO> getProductPageByWorkId(TikTokProductPageReqVO pageReqVO);


}