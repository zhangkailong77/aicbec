package com.srwasu.module.tiktok.dal.mysql.productcategorybrand;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productcategorybrand.TikTokProductCategoryBrandDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productcategorybrand.vo.*;

/**
 * 商品分类品牌 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductCategoryBrandMapper extends BaseMapperX<TikTokProductCategoryBrandDO> {

    default PageResult<TikTokProductCategoryBrandDO> selectPage(TikTokProductCategoryBrandPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductCategoryBrandDO>()
                .eqIfPresent(TikTokProductCategoryBrandDO::getCategoryId, reqVO.getCategoryId())
                .likeIfPresent(TikTokProductCategoryBrandDO::getBrandName, reqVO.getBrandName())
                .likeIfPresent(TikTokProductCategoryBrandDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductCategoryBrandDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductCategoryBrandDO::getId));
    }

}