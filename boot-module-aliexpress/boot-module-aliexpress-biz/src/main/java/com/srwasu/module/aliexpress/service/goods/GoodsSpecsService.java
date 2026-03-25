package com.srwasu.module.aliexpress.service.goods;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-商品规格 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsSpecsService {

    /**
     * 创建速卖通-商品规格
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsSpecs(@Valid GoodsSpecsSaveReqVO createReqVO);

    /**
     * 更新速卖通-商品规格
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsSpecs(@Valid GoodsSpecsSaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品规格
     *
     * @param id 编号
     */
    void deleteGoodsSpecs(Long id);

    /**
     * 获得速卖通-商品规格
     *
     * @param id 编号
     * @return 速卖通-商品规格
     */
    GoodsSpecsDO getGoodsSpecs(Long id);

    /**
     * 获得速卖通-商品规格分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品规格分页
     */
    PageResult<GoodsSpecsDO> getGoodsSpecsPage(GoodsSpecsPageReqVO pageReqVO);

}