package com.srwasu.module.ozon.service.category;

import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.controller.admin.category.vo.CategoryVO;
import com.srwasu.module.ozon.dal.dataobject.category.ProductCategoryDO;

import java.util.List;

/**
 * <p>
 * ozon商品分类表 服务类
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
public interface IProductCategoryService extends IService<ProductCategoryDO> {

    /**
     * 获取所有正常分类（作下拉列表用）
     * 已做分组处理
     * @return
     */
    List<CategoryVO> getAllList();
}
