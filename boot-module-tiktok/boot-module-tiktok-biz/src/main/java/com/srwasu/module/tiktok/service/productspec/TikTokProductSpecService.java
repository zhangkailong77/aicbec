package com.srwasu.module.tiktok.service.productspec;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productspec.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productspec.TikTokProductSpecDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * 商品规格 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductSpecService {

    /**
     * 创建商品规格
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductSpec(@Valid TikTokProductSpecSaveReqVO createReqVO);

    /**
     * 更新商品规格
     *
     * @param updateReqVO 更新信息
     */
    void updateProductSpec(@Valid TikTokProductSpecSaveReqVO updateReqVO);

    /**
     * 删除商品规格
     *
     * @param id 编号
     */
    void deleteProductSpec(Long id);

    /**
     * 获得商品规格
     *
     * @param id 编号
     * @return 商品规格
     */
    TikTokProductSpecDO getProductSpec(Long id);

    /**
     * 获得商品规格分页
     *
     * @param pageReqVO 分页查询
     * @return 商品规格分页
     */
    PageResult<TikTokProductSpecDO> getProductSpecPage(TikTokProductSpecPageReqVO pageReqVO);

}