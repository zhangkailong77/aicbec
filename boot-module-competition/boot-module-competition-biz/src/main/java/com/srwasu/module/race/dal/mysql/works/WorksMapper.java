package com.srwasu.module.race.dal.mysql.works;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.works.vo.WorksPageReqVO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 作品 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface WorksMapper extends BaseMapperX<WorksDO> {


    default PageResult<WorksDO> selectPage(WorksPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WorksDO>()
                .eqIfPresent(WorksDO::getScheduleId, reqVO.getScheduleId())
                .likeIfPresent(WorksDO::getName, reqVO.getName())
                .eqIfPresent(WorksDO::getUrl, reqVO.getUrl())
                .eqIfPresent(WorksDO::getTeamId, reqVO.getTeamId())
                .eqIfPresent(WorksDO::getType, reqVO.getType())
                .betweenIfPresent(WorksDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WorksDO::getId));
    }

}