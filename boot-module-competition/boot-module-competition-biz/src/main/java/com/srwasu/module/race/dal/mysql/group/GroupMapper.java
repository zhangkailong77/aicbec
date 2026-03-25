package com.srwasu.module.race.dal.mysql.group;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.group.vo.GroupPageReqVO;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 赛程分组 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface GroupMapper extends BaseMapperX<GroupDO> {

    default PageResult<GroupDO> selectPage(GroupPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GroupDO>()
                .eqIfPresent(GroupDO::getSId, reqVO.getSId())
                .eqIfPresent(GroupDO::getJIds, reqVO.getJIds())
                .eqIfPresent(GroupDO::getTIds, reqVO.getTIds())
                .betweenIfPresent(GroupDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GroupDO::getId));
    }

}