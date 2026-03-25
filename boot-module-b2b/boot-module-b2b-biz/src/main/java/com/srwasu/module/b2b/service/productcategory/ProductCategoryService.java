package com.srwasu.module.b2b.service.productcategory;

import com.srwasu.module.b2b.controller.admin.productcategory.vo.ProductCategoryPageReqVO;
import com.srwasu.module.b2b.controller.admin.productcategory.vo.ProductCategorySaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.productcategory.ProductCategoryDO;

import javax.validation.Valid;

/**
 * b2b-产品类目 Service 接口
 *
 * @author BOOT源码
 */
public interface ProductCategoryService {

    /**
     * 创建b2b-产品类目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategory(@Valid ProductCategorySaveReqVO createReqVO);

    /**
     * 更新b2b-产品类目
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategory(@Valid ProductCategorySaveReqVO updateReqVO);

    /**
     * 删除b2b-产品类目
     *
     * @param id 编号
     */
    void deleteProductCategory(Long id);

    /**
     * 获得b2b-产品类目
     *
     * @param id 编号
     * @return b2b-产品类目
     */
    ProductCategoryDO getProductCategory(Long id);

    /**
     * 获得b2b-产品类目分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-产品类目分页
     */
    String getProductCategoryPage(ProductCategoryPageReqVO pageReqVO);

}