package com.srwasu.module.ozon.service.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/8 22:29
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/8 22:29
 * @Descripttion:
 */


import com.baomidou.mybatisplus.extension.service.IService;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountProductDO;
import java.util.List;

public interface DiscountProductService extends IService<DiscountProductDO> {
    void addProductIdsToPromotion(Long promotionId, List<Long> productIds);

    default boolean addProductsToPromotion(Long promotionId, List<Long> productIds) {
        return false;
    }
    boolean deleteProductsFromPromotion(Long promotionId, List<Long> productIds); // 新增方法
}

