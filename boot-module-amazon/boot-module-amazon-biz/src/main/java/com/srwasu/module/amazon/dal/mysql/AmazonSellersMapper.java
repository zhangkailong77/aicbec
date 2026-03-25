package com.srwasu.module.amazon.dal.mysql;

import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.amazon.dal.dataobject.sellers.SellersDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 86185
 * @description 针对表【amazon_sellers】的数据库操作Mapper
 * @createDate 2024-01-11 10:02:22
 * @Entity com.srwasu.module.amazon.dal.dataobject.AmazonSellers
 */
@Mapper
public interface AmazonSellersMapper extends BaseMapperX<SellersDO> {


}
