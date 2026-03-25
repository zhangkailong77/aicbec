package com.srwasu.module.aliexpress.dal.mysql.buyerinfo;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.buyerinfo.BuyerInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.*;

/**
 * 速卖通-买家信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface BuyerInfoMapper extends BaseMapperX<BuyerInfoDO> {

    default PageResult<BuyerInfoDO> selectPage(BuyerInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BuyerInfoDO>()
                .likeIfPresent(BuyerInfoDO::getEngName, reqVO.getEngName())
                .likeIfPresent(BuyerInfoDO::getCnhName, reqVO.getCnhName())
                .eqIfPresent(BuyerInfoDO::getCountry, reqVO.getCountry())
                .eqIfPresent(BuyerInfoDO::getCity, reqVO.getCity())
                .eqIfPresent(BuyerInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(BuyerInfoDO::getTelephone, reqVO.getTelephone())
                .eqIfPresent(BuyerInfoDO::getEmail, reqVO.getEmail())
                .likeIfPresent(BuyerInfoDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(BuyerInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BuyerInfoDO::getId));
    }

}