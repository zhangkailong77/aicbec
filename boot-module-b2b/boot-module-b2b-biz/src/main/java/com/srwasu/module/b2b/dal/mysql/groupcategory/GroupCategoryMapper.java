package com.srwasu.module.b2b.dal.mysql.groupcategory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.groupcategory.GroupCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.groupcategory.vo.*;

/**
 * b2b-分组类别 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface GroupCategoryMapper extends BaseMapperX<GroupCategoryDO> {

    default PageResult<GroupCategoryDO> selectPage(GroupCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GroupCategoryDO>()
                .likeIfPresent(GroupCategoryDO::getName, reqVO.getName())
                .eqIfPresent(GroupCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(GroupCategoryDO::getSort, reqVO.getSort())
                .eqIfPresent(GroupCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(GroupCategoryDO::getLevel, reqVO.getLevel())
                .eqIfPresent(GroupCategoryDO::getUrl, reqVO.getUrl())
                .eqIfPresent(GroupCategoryDO::getChildren, reqVO.getChildNodes())
                .likeIfPresent(GroupCategoryDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(GroupCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GroupCategoryDO::getId));
    }

}