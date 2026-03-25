package com.srwasu.module.ozon.service.discount;
/*
 * @Author: Pear
 * @Date: 2025/2/8 23:15
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/8 23:15
 * @FilePath: com\srwasu\module\ozon\service\discount\IDiscountProductServiceImpl.java
 * @Descripttion:
 */

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountProductDO;
import com.srwasu.module.ozon.dal.mysql.discount.DiscountMapper;
import com.srwasu.module.ozon.dal.mysql.discount.DiscountProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Pear
 */
@Service
public class IDiscountProductServiceImpl extends ServiceImpl<DiscountProductMapper, DiscountProductDO> implements DiscountProductService {

    @Autowired
    private DiscountProductMapper discountProductMapper;

    @Autowired
    private DiscountMapper discountMapper;

    @Override
    public void addProductIdsToPromotion(Long promotionId, List<Long> productIds) {
        // 将商品ID列表转换为逗号分隔的字符串
        String productIdsStr = productIds.stream().map(String::valueOf).collect(Collectors.joining(","));
        discountProductMapper.addProductIdsToPromotion(promotionId, productIdsStr);
    }

    /**
     * 将商品添加到促销活动
     * @param promotionId 促销活动ID
     * @param productIds 商品ID列表
     * @return boolean 添加结果
     */
    @Override
    public boolean addProductsToPromotion(Long promotionId, List<Long> productIds) {
        try {
            // 确保 promotionId 是一个有效的数字
            if (promotionId == null) {
                throw new IllegalArgumentException("Invalid promotionId");
            }

            // 添加商品ID到促销活动
            addProductIdsToPromotion(promotionId, productIds);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean deleteProductsFromPromotion(Long promotionId, List<Long> productIds) {
        if (promotionId == null || productIds == null || productIds.isEmpty()) {
            throw new IllegalArgumentException("Invalid parameters");
        }

        // 将商品ID列表转换为逗号分隔的字符串
        String productIdsStr = productIds.stream().map(String::valueOf).collect(Collectors.joining(","));

        // 调用 Mapper 删除商品
        discountProductMapper.deleteProductsFromPromotion(promotionId, productIdsStr);

        return true;
    }

}
