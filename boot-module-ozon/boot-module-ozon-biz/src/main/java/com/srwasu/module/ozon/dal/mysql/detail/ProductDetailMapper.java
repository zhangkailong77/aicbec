package com.srwasu.module.ozon.dal.mysql.detail;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.controller.admin.product.vo.ProductVO;
import com.srwasu.module.ozon.controller.admin.stock.vo.StockProductVO;
import com.srwasu.module.ozon.dal.dataobject.detail.ProductDetailDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author lambyang
 * @since 2025-01-16
 */
@Mapper
public interface ProductDetailMapper extends BaseMapper<ProductDetailDO> {

    int deleteByProductId(@Param("id") Long productId);

}
