package com.srwasu.module.tiktok.dal.mysql.productspec;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productspec.TikTokProductSpecDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productspec.vo.*;

/**
 * 商品规格 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductSpecMapper extends BaseMapperX<TikTokProductSpecDO> {

    default PageResult<TikTokProductSpecDO> selectPage(TikTokProductSpecPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductSpecDO>()
                .likeIfPresent(TikTokProductSpecDO::getSpecName, reqVO.getSpecName())
                .eqIfPresent(TikTokProductSpecDO::getAddImage, reqVO.getAddImage())
                .eqIfPresent(TikTokProductSpecDO::getProductId, reqVO.getProductId())
                .likeIfPresent(TikTokProductSpecDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductSpecDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductSpecDO::getId));
    }

}