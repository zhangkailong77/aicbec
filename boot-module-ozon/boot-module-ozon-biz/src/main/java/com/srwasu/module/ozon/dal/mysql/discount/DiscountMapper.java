package com.srwasu.module.ozon.dal.mysql.discount;

/*
 * @Author: Pear
 * @Date: 2025/2/5 15:41
 * @LastEditors: Pear
 * @LastEditTime: 2025/2/5 15:41
 * @Descripttion:
 */

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.ozon.dal.dataobject.discount.DiscountDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author Pear
 */
@Mapper
public interface DiscountMapper extends BaseMapper<DiscountDO> {
    DiscountDO selectById(Long storeId, Long matchId, Long id);
}



