package com.srwasu.module.amazon.service.goodscategory;

import java.util.*;
import javax.validation.Valid;

import com.srwasu.module.amazon.controller.admin.goodscategory.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodscategory.GoodsCategoryDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * 商品分类 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsCategoryService {

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoodsCategory(@Valid GoodsCategorySaveReqVO createReqVO);

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsCategory(@Valid GoodsCategorySaveReqVO updateReqVO);

    /**
     * 删除商品分类
     *
     * @param id 编号
     */
    void deleteGoodsCategory(Long id);

    /**
     * 获得商品分类
     *
     * @param id 编号
     * @return 商品分类
     */
    GoodsCategoryDO getGoodsCategory(Integer id);

    /**
     * 获得商品分类分页
     *
     * @param pageReqVO 分页查询
     * @return 商品分类分页
     */
    PageResult<GoodsCategoryDO> getGoodsCategoryPage(GoodsCategoryPageReqVO pageReqVO);
    List<?> buildTree();

    Boolean fillChild(Long id);

    List<GoodsCategoryDO> getChildList(Long parentId, Boolean isContainSelf);
}
