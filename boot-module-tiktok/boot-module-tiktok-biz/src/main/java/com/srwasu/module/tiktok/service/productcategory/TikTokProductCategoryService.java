package com.srwasu.module.tiktok.service.productcategory;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productcategory.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productcategory.TikTokProductCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;

import java.util.List;

/**
 * 商品分类 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductCategoryService {

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategory(@Valid TikTokProductCategorySaveReqVO createReqVO);

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategory(@Valid TikTokProductCategorySaveReqVO updateReqVO);

    /**
     * 删除商品分类
     *
     * @param id 编号
     */
    void deleteProductCategory(Long id);

    /**
     * 获得商品分类
     *
     * @param id 编号
     * @return 商品分类
     */
    TikTokProductCategoryDO getProductCategory(Long id);

    /**
     * 获得商品分类分页
     *
     * @param pageReqVO 分页查询
     * @return 商品分类分页
     */
    PageResult<TikTokProductCategoryDO> getProductCategoryPage(TikTokProductCategoryPageReqVO pageReqVO);
    /**
     * 获得商品分类
     * @return 商品分类List
     */
    List<TikTokProductCategoryRespVO> queryProductCategorys();

}