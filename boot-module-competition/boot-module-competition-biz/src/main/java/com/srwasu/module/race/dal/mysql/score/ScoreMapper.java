package com.srwasu.module.race.dal.mysql.score;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.race.controller.admin.score.vo.*;

/**
 * 竞赛成绩 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ScoreMapper extends BaseMapperX<ScoreDO> {

    default PageResult<ScoreDO> selectPage(ScorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ScoreDO>()
                .eqIfPresent(ScoreDO::getTeamId, reqVO.getTeamId())
                .eqIfPresent(ScoreDO::getScore, reqVO.getScore())
                .eqIfPresent(ScoreDO::getMediaScore, reqVO.getMediaScore())
                .eqIfPresent(ScoreDO::getTotalScore, reqVO.getTotalScore())
                .betweenIfPresent(ScoreDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ScoreDO::getId));
    }

}