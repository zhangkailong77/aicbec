package com.srwasu.module.shopee.service.product;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.product.vo.*;
import com.srwasu.module.shopee.dal.dataobject.product.ShopeeProductDO;
import com.srwasu.framework.common.pojo.PageResult;
import java.util.*;

/**
 * shopee商品 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeProductService {

    /**
     * 创建shopee商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid ShopeeProductSaveReqVO createReqVO);

    /**
     * 更新shopee商品
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid ShopeeProductSaveReqVO updateReqVO);

    /**
     * 删除shopee商品
     *
     * @param id 编号
     */
    void deleteProduct(String id);

    /**
     * 获得shopee商品
     *
     * @return shopee商品
     */
    List<ShopeeProductDO>  getProduct(String ids);

    /**
     * 获得shopee商品分页
     *
     * @param pageReqVO 分页查询
     * @return shopee商品分页
     */
    PageResult<ShopeeProductDO> getProductPage(ShopeeProductPageReqVO pageReqVO);

    List<ShopeeProductDO> getShoppeeProducts(long sid);

    void upsweptProducts(String id,Integer status);

    ShopeeProductDO getProductData(Long ids);
}