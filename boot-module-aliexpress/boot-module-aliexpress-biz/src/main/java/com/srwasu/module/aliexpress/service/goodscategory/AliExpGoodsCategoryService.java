package com.srwasu.module.aliexpress.service.goodscategory;

import com.srwasu.module.aliexpress.controller.admin.goodscategory.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goodscategory.AliExpGoodsCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 速卖通-商品类别 Service 接口
 *
 * @author BOOT源码
 */
public interface AliExpGoodsCategoryService {

    /**
     * 创建速卖通-商品类别
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsCategory(@Valid AliExpGoodsCategorySaveReqVO createReqVO);

    /**
     * 更新速卖通-商品类别
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsCategory(@Valid AliExpGoodsCategorySaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品类别
     *
     * @param id 编号
     */
    void deleteGoodsCategory(Long id);

    /**
     * 获得速卖通-商品类别
     *
     * @param id 编号
     * @return 速卖通-商品类别
     */
    AliExpGoodsCategoryDO getGoodsCategory(Long id);

    /**
     * 获得速卖通-商品类别分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品类别分页
     */
    PageResult<AliExpGoodsCategoryDO> getGoodsCategoryPage(AliExpGoodsCategoryPageReqVO pageReqVO);

    List<?> buildTree(String param);

    Boolean fillChild(Long id);

    List<AliExpGoodsCategoryDO> getChildList(Long parentId, Boolean isContainSelf);
}