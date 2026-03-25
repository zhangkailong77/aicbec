package com.srwasu.module.race.dal.mysql.platformscore;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScorePageReqVO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 平台操作得分 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface PlatformScoreMapper extends BaseMapperX<PlatformScoreDO> {

    default PageResult<PlatformScoreDO> selectPage(PlatformScorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PlatformScoreDO>()
                .eqIfPresent(PlatformScoreDO::getType, reqVO.getType())
                .eqIfPresent(PlatformScoreDO::getTeamId, reqVO.getTeamId())
                .eqIfPresent(PlatformScoreDO::getScheduleId, reqVO.getScheduleId())
                .eqIfPresent(PlatformScoreDO::getGrade, reqVO.getGrade())
                .orderByDesc(PlatformScoreDO::getId));
    }

}