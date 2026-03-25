package com.srwasu.module.tiktok.dal.mysql.productimgref;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productimgref.TikTokProductImgRefDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productimgref.vo.*;

/**
 * TikTok-商品图片关联 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductImgRefMapper extends BaseMapperX<TikTokProductImgRefDO> {

    default PageResult<TikTokProductImgRefDO> selectPage(TikTokProductImgRefPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductImgRefDO>()
                .eqIfPresent(TikTokProductImgRefDO::getProductId, reqVO.getProductId())
                .eqIfPresent(TikTokProductImgRefDO::getFileId, reqVO.getFileId())
                .eqIfPresent(TikTokProductImgRefDO::getIsMain, reqVO.getIsMain())
                .likeIfPresent(TikTokProductImgRefDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductImgRefDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductImgRefDO::getId));
    }

}