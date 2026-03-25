package com.srwasu.module.lazada.service.product;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.product.vo.*;
import com.srwasu.module.lazada.dal.dataobject.product.LazadaProductDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada商品 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaProductService {

    /**
     * 创建lazada商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid ProductSaveReqVO createReqVO);

    /**
     * 更新lazada商品
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid ProductSaveReqVO updateReqVO);

    /**
     * 删除lazada商品
     *
     * @param id 编号
     */
    void deleteProduct(Long id);

    /**
     * 获得lazada商品
     *
     * @param id 编号
     * @return lazada商品
     */
    LazadaProductDO getProduct(Long id);

    /**
     * 获得lazada商品分页
     *
     * @param pageReqVO 分页查询
     * @return lazada商品分页
     */
    PageResult<LazadaProductDO> getProductPage(ProductPageReqVO pageReqVO);

}