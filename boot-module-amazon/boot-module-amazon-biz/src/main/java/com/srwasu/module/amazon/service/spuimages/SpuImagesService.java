package com.srwasu.module.amazon.service.spuimages;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesPageReqVO;
import com.srwasu.module.amazon.controller.admin.spuimages.vo.SpuImagesSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.spuimages.SpuImagesDO;

import javax.validation.Valid;

/**
 * 商品图片 Service 接口
 *
 * @author BOOT源码
 */
public interface SpuImagesService {

    /**
     * 创建商品图片
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSpuImages(@Valid SpuImagesSaveReqVO createReqVO);

    /**
     * 更新商品图片
     *
     * @param updateReqVO 更新信息
     */
    void updateSpuImages(@Valid SpuImagesSaveReqVO updateReqVO);

    /**
     * 删除商品图片
     *
     * @param id 编号
     */
    void deleteSpuImages(Integer id);

    /**
     * 获得商品图片
     *
     * @param id 编号
     * @return 商品图片
     */
    SpuImagesDO getSpuImages(Integer id);

    /**
     * 获得商品图片分页
     *
     * @param pageReqVO 分页查询
     * @return 商品图片分页
     */
    PageResult<SpuImagesDO> getSpuImagesPage(SpuImagesPageReqVO pageReqVO);

}
