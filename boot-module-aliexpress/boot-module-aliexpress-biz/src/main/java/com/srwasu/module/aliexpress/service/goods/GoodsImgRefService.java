package com.srwasu.module.aliexpress.service.goods;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsImgRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-商品图片关联 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsImgRefService {

    /**
     * 创建速卖通-商品图片关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsImgRef(@Valid GoodsImgRefSaveReqVO createReqVO);

    /**
     * 更新速卖通-商品图片关联
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsImgRef(@Valid GoodsImgRefSaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品图片关联
     *
     * @param id 编号
     */
    void deleteGoodsImgRef(Long id);

    /**
     * 获得速卖通-商品图片关联
     *
     * @param id 编号
     * @return 速卖通-商品图片关联
     */
    GoodsImgRefDO getGoodsImgRef(Long id);

    /**
     * 获得速卖通-商品图片关联分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品图片关联分页
     */
    PageResult<GoodsImgRefDO> getGoodsImgRefPage(GoodsImgRefPageReqVO pageReqVO);

}