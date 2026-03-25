package com.srwasu.module.tiktok.service.productbundles;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesPageReqVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesRespVO;
import com.srwasu.module.tiktok.controller.admin.productbundles.vo.ProductBundlesSaveReqVO;

import javax.validation.Valid;

/**
 * tiktok产品捆绑包 Service 接口
 *
 * @author 管理员账号
 */
public interface ProductBundlesService {

    /**
     * 创建tiktok产品捆绑包
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductBundles(@Valid ProductBundlesSaveReqVO createReqVO);

    /**
     * 更新tiktok产品捆绑包
     *
     * @param updateReqVO 更新信息
     */
    void updateProductBundles(@Valid ProductBundlesSaveReqVO updateReqVO);

    /**
     * 删除tiktok产品捆绑包
     *
     * @param id 编号
     */
    void deleteProductBundles(Long id);

    /**
     * 获得tiktok产品捆绑包
     *
     * @param id 编号
     * @return tiktok产品捆绑包
     */
    ProductBundlesRespVO getProductBundles(Long id);

    /**
     * 获得tiktok产品捆绑包分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok产品捆绑包分页
     */
    PageResult<ProductBundlesRespVO> getProductBundlesPage(ProductBundlesPageReqVO pageReqVO);

}