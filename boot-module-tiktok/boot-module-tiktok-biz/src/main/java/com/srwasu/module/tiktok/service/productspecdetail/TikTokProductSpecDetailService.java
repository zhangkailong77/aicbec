package com.srwasu.module.tiktok.service.productspecdetail;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productspecdetail.TikTokProductSpecDetailDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * 商品规格详情 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductSpecDetailService {

    /**
     * 创建商品规格详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductSpecDetail(@Valid TikTokProductSpecDetailSaveReqVO createReqVO);

    /**
     * 更新商品规格详情
     *
     * @param updateReqVO 更新信息
     */
    void updateProductSpecDetail(@Valid TikTokProductSpecDetailSaveReqVO updateReqVO);

    /**
     * 删除商品规格详情
     *
     * @param id 编号
     */
    void deleteProductSpecDetail(Integer id);

    /**
     * 获得商品规格详情
     *
     * @param id 编号
     * @return 商品规格详情
     */
    TikTokProductSpecDetailDO getProductSpecDetail(Integer id);

    /**
     * 获得商品规格详情分页
     *
     * @param pageReqVO 分页查询
     * @return 商品规格详情分页
     */
    PageResult<TikTokProductSpecDetailDO> getProductSpecDetailPage(TikTokProductSpecDetailPageReqVO pageReqVO);

}