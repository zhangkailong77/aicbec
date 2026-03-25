package com.srwasu.module.ozon.service.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/5 15:44
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/5 15:44
 * @Descripttion:
 */

import com.srwasu.module.ozon.dal.dataobject.discount.DiscountDO;

import java.util.List;

/**
 * @author Pear
 */
public interface DiscountService {


    DiscountDO createPromotion(DiscountDO promotion);
    boolean deletePromotion(Long id, Long storeId, Long matchId);

    List<DiscountDO> getListByParams(Long storeId, Long matchId);
    DiscountDO getPromotionDetail(Long id, Long storeId, Long matchId);
}
