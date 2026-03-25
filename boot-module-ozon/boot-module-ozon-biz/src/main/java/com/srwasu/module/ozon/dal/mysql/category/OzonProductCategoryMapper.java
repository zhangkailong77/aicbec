package com.srwasu.module.ozon.dal.mysql.category;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.dal.dataobject.category.ProductCategoryDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * ozon商品分类表 Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface OzonProductCategoryMapper extends BaseMapper<ProductCategoryDO> {
}
