package com.srwasu.module.shopee.dal.mysql.store;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.store.StoreDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.store.vo.*;

/**
 * shopee-店铺 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface StoreMapper extends BaseMapperX<StoreDO> {

    default PageResult<StoreDO> selectPage(StorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StoreDO>()
                .eqIfPresent(StoreDO::getSId, reqVO.getSId())
                .betweenIfPresent(StoreDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(StoreDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(StoreDO::getLogo, reqVO.getLogo())
                .eqIfPresent(StoreDO::getDescription, reqVO.getDescription())
                .eqIfPresent(StoreDO::getType, reqVO.getType())
                .likeIfPresent(StoreDO::getName, reqVO.getName())
                .eqIfPresent(StoreDO::getCard, reqVO.getCard())
                .orderByDesc(StoreDO::getId));
    }

}