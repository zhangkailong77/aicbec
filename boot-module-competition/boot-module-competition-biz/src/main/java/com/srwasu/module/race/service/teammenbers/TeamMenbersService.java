package com.srwasu.module.race.service.teammenbers;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.teammenbers.vo.*;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 参赛队员团队关联表	 Service 接口
 *
 * @author 评委2
 */
public interface TeamMenbersService {

    /**
     * 创建参赛队员团队关联表	
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTeamMenbers(@Valid TeamMenbersSaveReqVO createReqVO);

    /**
     * 更新参赛队员团队关联表	
     *
     * @param updateReqVO 更新信息
     */
    void updateTeamMenbers(@Valid TeamMenbersSaveReqVO updateReqVO);

    /**
     * 删除参赛队员团队关联表	
     *
     * @param id 编号
     */
    void deleteTeamMenbers(Integer id);

    /**
     * 获得参赛队员团队关联表	
     *
     * @param id 编号
     * @return 参赛队员团队关联表	
     */
    TeamMenbersDO getTeamMenbers(Integer id);

    /**
     * 获得参赛队员团队关联表	分页
     *
     * @param pageReqVO 分页查询
     * @return 参赛队员团队关联表	分页
     */
    PageResult<TeamMenbersDO> getTeamMenbersPage(TeamMenbersPageReqVO pageReqVO);


    /**
     * TODO
     *
     * @Description 获取当前登录人的团队信息
     * @Param id
     * @Return java.util.List<com.srwasu.module.race.controller.admin.teammenbers.vo.TeamAndTeacherMenbersReqVO>
     * @Author
     * @Date
     **/

    TeamAndTeacherMenbersResVO getTeamInfo(Long id);
}