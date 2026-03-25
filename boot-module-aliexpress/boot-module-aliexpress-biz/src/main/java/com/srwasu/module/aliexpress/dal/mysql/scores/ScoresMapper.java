package com.srwasu.module.aliexpress.dal.mysql.scores;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresPageReqVO;
import com.srwasu.module.aliexpress.dal.dataobject.scores.ScoresDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 速卖通发货退货计分 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface ScoresMapper extends BaseMapperX<ScoresDO> {

    default PageResult<ScoresDO> selectPage(ScoresPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ScoresDO>()
                .eqIfPresent(ScoresDO::getTScore, reqVO.getTScore())
                .eqIfPresent(ScoresDO::getTScore1, reqVO.getTScore1())
                .eqIfPresent(ScoresDO::getTScore2, reqVO.getTScore2())
                .eqIfPresent(ScoresDO::getFScore, reqVO.getFScore())
                .likeIfPresent(ScoresDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(ScoresDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ScoresDO::getId));
    }

}