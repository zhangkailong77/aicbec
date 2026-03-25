package com.srwasu.module.shopee.dal.mysql.address;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.address.AddressDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.address.vo.*;

/**
 * shioee发货地址 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface AddressMapper extends BaseMapperX<AddressDO> {

    default PageResult<AddressDO> selectPage(AddressPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AddressDO>()
                .eqIfPresent(AddressDO::getSId, reqVO.getSId())
                .betweenIfPresent(AddressDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(AddressDO::getName, reqVO.getName())
                .eqIfPresent(AddressDO::getPhone, reqVO.getPhone())
                .eqIfPresent(AddressDO::getAddress, reqVO.getAddress())
                .eqIfPresent(AddressDO::getFlag1, reqVO.getFlag1())
                .eqIfPresent(AddressDO::getFlag2, reqVO.getFlag2())
                .eqIfPresent(AddressDO::getFlag3, reqVO.getFlag3())
                .orderByDesc(AddressDO::getId));
    }

}