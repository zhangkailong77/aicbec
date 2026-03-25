package com.srwasu.module.tiktok.dal.mysql.productspecdetail;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productspecdetail.TikTokProductSpecDetailDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productspecdetail.vo.*;

/**
 * 商品规格详情 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductSpecDetailMapper extends BaseMapperX<TikTokProductSpecDetailDO> {

    default PageResult<TikTokProductSpecDetailDO> selectPage(TikTokProductSpecDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductSpecDetailDO>()
                .eqIfPresent(TikTokProductSpecDetailDO::getSpecId, reqVO.getSpecId())
                .likeIfPresent(TikTokProductSpecDetailDO::getOptionName, reqVO.getOptionName())
                .eqIfPresent(TikTokProductSpecDetailDO::getOptionImage, reqVO.getOptionImage())
                .likeIfPresent(TikTokProductSpecDetailDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductSpecDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductSpecDetailDO::getId));
    }

}