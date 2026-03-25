package com.srwasu.module.race.service.schedules;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.race.controller.admin.schedules.vo.*;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 赛程 Service 接口
 *
 * @author 评委2
 */
public interface SchedulesService {
    boolean isExists(Integer jId,Integer sid);
    boolean isExists1(Integer jId,Integer sid);
    List<TeamsDO> getP();
    Boolean updateDetailList(getDetailRespVO getDetailResp);

    List<Map<String,Long>> getIndexAll();

    List<getGradingProgressListVO> getGradingProgressList(Integer id);

    /**
     * 根据赛程id获取团队得分列表
     *
     * @param id
     * @return {@link PageResult}<{@link getListRespVO}>
     */
    PageResult<getListRespVO> getListPage(Integer id,Integer pageSize,Integer pageIndex);
    PageResult<getListRespVO> getListPageZ(Integer id,Integer pageSize,Integer pageIndex);

    PageResult<getListRespVO> select(Integer id,Integer pageSize,Integer pageIndex);
    PageResult<getDetailRespVO> select11(Integer id,Integer pageSize,Integer pageIndex);
    PageResult<getDetailRespVO> getDetailListPage(Integer id,Integer pageSize,Integer pageIndex);
    PageResult<getDetailRespVO> getDetailListPageZ(Integer id,Integer pageSize,Integer pageIndex);
    /**
     * 创建赛程
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSchedules(@Valid SchedulesSaveReqVO createReqVO);
    /**
     * 获得赛程分组列表
     *
     * @param sId 赛程id
     *  count 分组数量
     * @return 编号
     */
    List<GroupDO> getSchedulesGroup(Integer sId,Integer count);



    /**
     * 更新赛程
     *
     * @param updateReqVO 更新信息
     */
    void updateSchedules(@Valid SchedulesSaveReqVO updateReqVO);

    /**
     * 删除赛程
     *
     * @param id 编号
     */
    void deleteSchedules(Integer id);

    /**
     * 获得赛程
     *
     * @param id 编号
     * @return 赛程
     */
    SchedulesRespVO getSchedules(Integer id);

    /**
     * 获得赛程分页
     *
     * @param pageReqVO 分页查询
     * @return 赛程分页
     */
    PageResult<SchedulesDO> getSchedulesPage(SchedulesPageReqVO pageReqVO);
    List<Integer> getTeams(Integer id);

}