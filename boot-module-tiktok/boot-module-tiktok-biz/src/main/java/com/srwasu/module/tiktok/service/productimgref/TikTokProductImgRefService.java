package com.srwasu.module.tiktok.service.productimgref;

import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.productimgref.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.productimgref.TikTokProductImgRefDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * TikTok-商品图片关联 Service 接口
 *
 * @author BOOT源码
 */
public interface TikTokProductImgRefService {

    /**
     * 创建TikTok-商品图片关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductImgRef(@Valid TikTokProductImgRefSaveReqVO createReqVO);

    /**
     * 更新TikTok-商品图片关联
     *
     * @param updateReqVO 更新信息
     */
    void updateProductImgRef(@Valid TikTokProductImgRefSaveReqVO updateReqVO);

    /**
     * 删除TikTok-商品图片关联
     *
     * @param id 编号
     */
    void deleteProductImgRef(Long id);

    /**
     * 获得TikTok-商品图片关联
     *
     * @param id 编号
     * @return TikTok-商品图片关联
     */
    TikTokProductImgRefDO getProductImgRef(Long id);

    /**
     * 获得TikTok-商品图片关联分页
     *
     * @param pageReqVO 分页查询
     * @return TikTok-商品图片关联分页
     */
    PageResult<TikTokProductImgRefDO> getProductImgRefPage(TikTokProductImgRefPageReqVO pageReqVO);

}