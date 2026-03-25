package com.srwasu.module.tiktok.service.productcategorybrand;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productcategorybrand.TikTokProductCategoryBrandDO;
import com.srwasu.framework.common.pojo.PageResult;

import java.util.List;

/**
 * 商品分类品牌 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductCategoryBrandService {

    /**
     * 创建商品分类品牌
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryBrand(@Valid TikTokProductCategoryBrandSaveReqVO createReqVO);

    /**
     * 更新商品分类品牌
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryBrand(@Valid TikTokProductCategoryBrandSaveReqVO updateReqVO);

    /**
     * 删除商品分类品牌
     *
     * @param id 编号
     */
    void deleteProductCategoryBrand(Long id);

    /**
     * 获得商品分类品牌
     *
     * @param id 编号
     * @return 商品分类品牌
     */
    TikTokProductCategoryBrandDO getProductCategoryBrand(Long id);

    /**
     * 获得商品分类品牌分页
     *
     * @param pageReqVO 分页查询
     * @return 商品分类品牌分页
     */
    PageResult<TikTokProductCategoryBrandDO> getProductCategoryBrandPage(TikTokProductCategoryBrandPageReqVO pageReqVO);
    /**
     * 通过商品分类获得商品品牌列表
     *
     * @return 商品分类品牌列表
     */
    List<TikTokProductCategoryBrandRespVO> queryBrandListByCategory(String categoryId);
}