package com.srwasu.module.aliexpress.service.scores;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresPageReqVO;
import com.srwasu.module.aliexpress.controller.admin.scores.vo.ScoresSaveReqVO;
import com.srwasu.module.aliexpress.dal.dataobject.scores.ScoresDO;

import javax.validation.Valid;

/**
 * 速卖通发货退货计分 Service 接口
 *
 * @author 管理员账号
 */
public interface ScoresService {

    /**
     * 创建速卖通发货退货计分
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createScores(@Valid ScoresSaveReqVO createReqVO);

    /**
     * 更新速卖通发货退货计分
     *
     * @param updateReqVO 更新信息
     */
    void updateScores(@Valid ScoresSaveReqVO updateReqVO);

    /**
     * 删除速卖通发货退货计分
     *
     * @param id 编号
     */
    void deleteScores(Integer id);

    /**
     * 获得速卖通发货退货计分
     *
     * @param id 编号
     * @return 速卖通发货退货计分
     */
    ScoresDO getScores(Integer id);

    /**
     * 获得速卖通发货退货计分分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通发货退货计分分页
     */
    PageResult<ScoresDO> getScoresPage(ScoresPageReqVO pageReqVO);

}