package com.srwasu.module.amazon.dal.mysql.goodscategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.goodscategory.vo.GoodsCategoryPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.goodscategory.GoodsCategoryDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品分类 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GoodsCategoryMapper extends BaseMapperX<GoodsCategoryDO> {

    default PageResult<GoodsCategoryDO> selectPage(GoodsCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoodsCategoryDO>()
                .eqIfPresent(GoodsCategoryDO::getName, reqVO.getName())
                .eqIfPresent(GoodsCategoryDO::getChildNodes, reqVO.getChildNodes())
                .eqIfPresent(GoodsCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(GoodsCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(GoodsCategoryDO::getLevel, reqVO.getLevel())
                .eqIfPresent(GoodsCategoryDO::getSort, reqVO.getSort())
                .orderByDesc(GoodsCategoryDO::getId));
    }

}
