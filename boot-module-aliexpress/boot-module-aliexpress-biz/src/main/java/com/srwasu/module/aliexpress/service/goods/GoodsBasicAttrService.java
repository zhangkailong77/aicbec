package com.srwasu.module.aliexpress.service.goods;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.GoodsBasicAttrDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-商品基本属性 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsBasicAttrService {

    /**
     * 创建速卖通-商品基本属性
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsBasicAttr(@Valid GoodsBasicAttrSaveReqVO createReqVO);

    /**
     * 更新速卖通-商品基本属性
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsBasicAttr(@Valid GoodsBasicAttrSaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品基本属性
     *
     * @param id 编号
     */
    void deleteGoodsBasicAttr(Long id);

    /**
     * 获得速卖通-商品基本属性
     *
     * @param id 编号
     * @return 速卖通-商品基本属性
     */
    GoodsBasicAttrDO getGoodsBasicAttr(Long id);

    /**
     * 获得速卖通-商品基本属性分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品基本属性分页
     */
    PageResult<GoodsBasicAttrDO> getGoodsBasicAttrPage(GoodsBasicAttrPageReqVO pageReqVO);

}