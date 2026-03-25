package com.srwasu.module.lazada.dal.mysql.store;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.store.LazadaStoreDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.store.vo.*;

/**
 * lazada-店铺 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaStoreMapper extends BaseMapperX<LazadaStoreDO> {

    default PageResult<LazadaStoreDO> selectPage(LazadaStorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaStoreDO>()
                .eqIfPresent(LazadaStoreDO::getSId, reqVO.getSId())
                .betweenIfPresent(LazadaStoreDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(LazadaStoreDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(LazadaStoreDO::getLogo, reqVO.getLogo())
                .eqIfPresent(LazadaStoreDO::getDescription, reqVO.getDescription())
                .eqIfPresent(LazadaStoreDO::getType, reqVO.getType())
                .likeIfPresent(LazadaStoreDO::getName, reqVO.getName())
                .eqIfPresent(LazadaStoreDO::getCard, reqVO.getCard())
                .eqIfPresent(LazadaStoreDO::getNameEnglish, reqVO.getNameEnglish())
                .eqIfPresent(LazadaStoreDO::getStroeLink, reqVO.getStroeLink())
                .eqIfPresent(LazadaStoreDO::getShowModel, reqVO.getShowModel())
                .eqIfPresent(LazadaStoreDO::getBanner, reqVO.getBanner())
                .orderByDesc(LazadaStoreDO::getId));
    }

}