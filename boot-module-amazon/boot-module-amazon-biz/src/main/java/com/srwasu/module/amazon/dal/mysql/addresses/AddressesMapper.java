package com.srwasu.module.amazon.dal.mysql.addresses;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.addresses.vo.AddressesPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.addresses.AddressesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 地址 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AddressesMapper extends BaseMapperX<AddressesDO> {

    default PageResult<AddressesDO> selectPage(AddressesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AddressesDO>()
                .eqIfPresent(AddressesDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(AddressesDO::getAddress, reqVO.getAddress())
                .eqIfPresent(AddressesDO::getAddress2, reqVO.getAddress2())
                .eqIfPresent(AddressesDO::getCity, reqVO.getCity())
                .eqIfPresent(AddressesDO::getProvince, reqVO.getProvince())
                .eqIfPresent(AddressesDO::getCountry, reqVO.getCountry())
                .eqIfPresent(AddressesDO::getPostcode, reqVO.getPostcode())
                .eqIfPresent(AddressesDO::getTelephone, reqVO.getTelephone())
                .eqIfPresent(AddressesDO::getType, reqVO.getType())
                .eqIfPresent(AddressesDO::getEnable, reqVO.getEnable())
                .betweenIfPresent(AddressesDO::getDeliveryDate, reqVO.getDeliveryDate())
                .eqIfPresent(AddressesDO::getInstructions, reqVO.getInstructions())
                .likeIfPresent(AddressesDO::getFullName, reqVO.getFullName())
                .betweenIfPresent(AddressesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AddressesDO::getId));
    }

}
