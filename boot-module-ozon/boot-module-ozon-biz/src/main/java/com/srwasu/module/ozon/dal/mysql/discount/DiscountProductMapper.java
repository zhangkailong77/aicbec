package com.srwasu.module.ozon.dal.mysql.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/8 15:50
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/8 15:50
 * @Descripttion:
 */

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountProductDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface DiscountProductMapper extends BaseMapper<DiscountProductDO> {
    // 自定义的 SQL 方法可以放在这里
    @Update("UPDATE ozon_promotion SET product_ids = CONCAT(IFNULL(product_ids, ''), #{productIds}) WHERE id = #{promotionId}")
    void addProductIdsToPromotion(@Param("promotionId") Long promotionId, @Param("productIds") String productIds);
    /**
     * 删除促销活动中的商品
     * @param promotionId 促销活动ID
     * @param productIdsStr 商品ID列表（逗号分隔的字符串）
     */
    void deleteProductsFromPromotion(@Param("promotionId") Long promotionId, @Param("productIdsStr") String productIdsStr);
}
