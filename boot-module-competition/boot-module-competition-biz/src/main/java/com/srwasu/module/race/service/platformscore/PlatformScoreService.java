package com.srwasu.module.race.service.platformscore;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScorePageReqVO;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScoreSaveReqVO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;

import javax.validation.Valid;

/**
 * 平台操作得分 Service 接口
 *
 * @author BOOT源码
 */
public interface PlatformScoreService {

    /**
     * 创建平台操作得分
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPlatformScore(@Valid PlatformScoreSaveReqVO createReqVO);

    /**
     * 更新平台操作得分
     *
     * @param updateReqVO 更新信息
     */
    void updatePlatformScore(@Valid PlatformScoreSaveReqVO updateReqVO);

    /**
     * 删除平台操作得分
     *
     * @param id 编号
     */
    void deletePlatformScore(Integer id);

    /**
     * 获得平台操作得分
     *
     * @param id 编号
     * @return 平台操作得分
     */
    PlatformScoreDO getPlatformScore(Integer id);

    /**
     * 获得平台操作得分分页
     *
     * @param pageReqVO 分页查询
     * @return 平台操作得分分页
     */
    PageResult<PlatformScoreDO> getPlatformScorePage(PlatformScorePageReqVO pageReqVO);

    Boolean updateStatus(PlatformScoreSaveReqVO createReqVO);
    Boolean updateEvaluateAi(PlatformScoreSaveReqVO createReqVO);
}