package com.srwasu.module.race.service.teams;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsIndexVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsPageReqVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsRespVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsSaveReqVO;

import javax.validation.Valid;
import java.util.List;

/**
 * 竞赛单元团队 Service 接口
 *
 * @author 评委2
 */
public interface TeamsService {

    List<TeamsIndexVO> getIndex();

    Boolean importTeams(List<TeamsRespVO> list);
    /**
     * 创建竞赛单元团队
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTeams(@Valid TeamsSaveReqVO createReqVO);

    /**
     * 更新竞赛单元团队
     *
     * @param updateReqVO 更新信息
     */
    void updateTeams(@Valid TeamsSaveReqVO updateReqVO);

    /**
     * 删除竞赛单元团队
     *
     * @param id 编号
     */
    void deleteTeams(Integer id);

    /**
     * 获得竞赛单元团队
     *
     * @param id 编号
     * @return 竞赛单元团队
     */
    TeamsRespVO getTeams(Integer id);

    /**
     * 获得竞赛单元团队分页
     *
     * @param pageReqVO 分页查询
     * @return 竞赛单元团队分页
     */
    PageResult<TeamsRespVO> getTeamsPage(TeamsPageReqVO pageReqVO);

}