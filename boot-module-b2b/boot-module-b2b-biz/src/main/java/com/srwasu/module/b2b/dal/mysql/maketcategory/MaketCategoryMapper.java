package com.srwasu.module.b2b.dal.mysql.maketcategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.maketcategory.MaketCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.maketcategory.vo.*;

/**
 * b2b-市场类目 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface MaketCategoryMapper extends BaseMapperX<MaketCategoryDO> {

    default PageResult<MaketCategoryDO> selectPage(MaketCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaketCategoryDO>()
                .likeIfPresent(MaketCategoryDO::getName, reqVO.getName())
                .eqIfPresent(MaketCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(MaketCategoryDO::getSort, reqVO.getSort())
                .eqIfPresent(MaketCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(MaketCategoryDO::getLevel, reqVO.getLevel())
                .eqIfPresent(MaketCategoryDO::getUrl, reqVO.getUrl())
                .eqIfPresent(MaketCategoryDO::getChildNodes, reqVO.getChildNodes())
                .likeIfPresent(MaketCategoryDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(MaketCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MaketCategoryDO::getId));
    }

}