package com.srwasu.module.aliexpress.service.goods;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsSpecsSkuDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-商品规格-最小存货单位 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsSpecsSkuService {

    /**
     * 创建速卖通-商品规格-最小存货单位
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsSpecsSku(@Valid GoodsSpecsSkuSaveReqVO createReqVO);

    /**
     * 更新速卖通-商品规格-最小存货单位
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsSpecsSku(@Valid GoodsSpecsSkuSaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品规格-最小存货单位
     *
     * @param id 编号
     */
    void deleteGoodsSpecsSku(Long id);

    /**
     * 获得速卖通-商品规格-最小存货单位
     *
     * @param id 编号
     * @return 速卖通-商品规格-最小存货单位
     */
    GoodsSpecsSkuDO getGoodsSpecsSku(Long id);

    /**
     * 获得速卖通-商品规格-最小存货单位分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品规格-最小存货单位分页
     */
    PageResult<GoodsSpecsSkuDO> getGoodsSpecsSkuPage(GoodsSpecsSkuPageReqVO pageReqVO);

}