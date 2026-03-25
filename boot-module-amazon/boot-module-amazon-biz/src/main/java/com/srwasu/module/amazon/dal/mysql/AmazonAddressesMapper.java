package com.srwasu.module.amazon.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 86185
 * @description 针对表【amazon_addresses】的数据库操作Mapper
 * @createDate 2024-01-11 10:02:22
 * @Entity com.srwasu.module.amazon.dal.dataobject.AmazonAddresses
 */
@Mapper
public interface AmazonAddressesMapper extends BaseMapper<AddressesDO> {


}
