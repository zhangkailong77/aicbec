package com.srwasu.module.b2b.dal.mysql.productcategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.productcategory.ProductCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.productcategory.vo.*;

/**
 * b2b-产品类目 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface ProductCategoryMapper extends BaseMapperX<ProductCategoryDO> {

    default PageResult<ProductCategoryDO> selectPage(ProductCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductCategoryDO>()
                .likeIfPresent(ProductCategoryDO::getName, reqVO.getName())
                .eqIfPresent(ProductCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ProductCategoryDO::getSort, reqVO.getSort())
                .eqIfPresent(ProductCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProductCategoryDO::getLevel, reqVO.getLevel())
                .eqIfPresent(ProductCategoryDO::getUrl, reqVO.getUrl())
                .eqIfPresent(ProductCategoryDO::getChildNodes, reqVO.getChildNodes())
                .likeIfPresent(ProductCategoryDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ProductCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductCategoryDO::getId));
    }

}