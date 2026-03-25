package com.srwasu.module.tiktok.dal.mysql.productcategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.tiktok.dal.dataobject.productcategory.TikTokProductCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.tiktok.controller.admin.productcategory.vo.*;

/**
 * 商品分类 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface TikTokProductCategoryMapper extends BaseMapperX<TikTokProductCategoryDO> {

    default PageResult<TikTokProductCategoryDO> selectPage(TikTokProductCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TikTokProductCategoryDO>()
                .likeIfPresent(TikTokProductCategoryDO::getCategoryName, reqVO.getCategoryName())
                .likeIfPresent(TikTokProductCategoryDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(TikTokProductCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TikTokProductCategoryDO::getId));
    }

}