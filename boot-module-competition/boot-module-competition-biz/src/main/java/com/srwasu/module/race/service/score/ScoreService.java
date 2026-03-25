package com.srwasu.module.race.service.score;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.score.vo.*;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 竞赛成绩 Service 接口
 *
 * @author 管理员账号
 */
public interface ScoreService {

    /**
     * 创建竞赛成绩
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createScore(@Valid ScoreSaveReqVO createReqVO);

    /**
     * 更新竞赛成绩
     *
     * @param updateReqVO 更新信息
     */
    void updateScore(@Valid ScoreSaveReqVO updateReqVO);

    /**
     * 删除竞赛成绩
     *
     * @param id 编号
     */
    void deleteScore(Long id);

    /**
     * 获得竞赛成绩
     *
     * @param id 编号
     * @return 竞赛成绩
     */
    ScoreDO getScore(Long id,Long scheduleId);

    /**
     * 获得竞赛成绩分页
     *
     * @param pageReqVO 分页查询
     * @return 竞赛成绩分页
     */
    PageResult<ScoreDO> getScorePage(ScorePageReqVO pageReqVO);

}