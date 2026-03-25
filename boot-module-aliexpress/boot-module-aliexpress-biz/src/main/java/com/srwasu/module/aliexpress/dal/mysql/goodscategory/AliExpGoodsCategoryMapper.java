package com.srwasu.module.aliexpress.dal.mysql.goodscategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.goodscategory.AliExpGoodsCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.goodscategory.vo.*;

/**
 * 速卖通-商品类别 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AliExpGoodsCategoryMapper extends BaseMapperX<AliExpGoodsCategoryDO> {

    default PageResult<AliExpGoodsCategoryDO> selectPage(AliExpGoodsCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AliExpGoodsCategoryDO>()
                .likeIfPresent(AliExpGoodsCategoryDO::getName, reqVO.getName())
                .eqIfPresent(AliExpGoodsCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(AliExpGoodsCategoryDO::getSort, reqVO.getSort())
                .eqIfPresent(AliExpGoodsCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AliExpGoodsCategoryDO::getLevel, reqVO.getLevel())
                .eqIfPresent(AliExpGoodsCategoryDO::getUrl, reqVO.getUrl())
                .eqIfPresent(AliExpGoodsCategoryDO::getChildNodes, reqVO.getChildNodes())
                .likeIfPresent(AliExpGoodsCategoryDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(AliExpGoodsCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AliExpGoodsCategoryDO::getId));
    }

}