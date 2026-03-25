package com.srwasu.module.race.dal.mysql.schedules;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.schedules.vo.SchedulesPageReqVO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 赛程 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface SchedulesMapper extends BaseMapperX<SchedulesDO> {

    @Select("SELECT rs.* \n" +
            "FROM race_team_menbers rt\n" +
            "JOIN race_schedules rs ON FIND_IN_SET(rt.tid, rs.team_ids) > 0\n" +
            "WHERE rt.phone = #{phone} " +
            "AND rt.deleted = 0 \n" +
            "AND rs.deleted = 0\n" +
            "AND NOW() BETWEEN rs.start_time AND rs.end_time;")
    SchedulesDO getTimes(@Param("phone") String phone);

    /**
     * 已结束的不展示
     * @param reqVO
     * @return {@link PageResult}<{@link SchedulesDO}>
     */
    default PageResult<SchedulesDO> selectPage(SchedulesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SchedulesDO>()
                .likeIfPresent(SchedulesDO::getName, reqVO.getName())
                .likeIfPresent(SchedulesDO::getProvince, reqVO.getProvince())
                .eqIfPresent(SchedulesDO::getType, reqVO.getType())
                .betweenIfPresent(SchedulesDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(SchedulesDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(SchedulesDO::getPstartTime, reqVO.getPstartTime())
                .betweenIfPresent(SchedulesDO::getPendTime, reqVO.getPendTime())
                .eqIfPresent(SchedulesDO::getTeamIds, reqVO.getTeamIds())
                .eqIfPresent(SchedulesDO::getJuryIds, reqVO.getJuryIds())
                .betweenIfPresent(SchedulesDO::getCreateTime, reqVO.getCreateTime())
//                .apply("pend_time > NOW()")
                .orderByDesc(SchedulesDO::getId));
    }

}