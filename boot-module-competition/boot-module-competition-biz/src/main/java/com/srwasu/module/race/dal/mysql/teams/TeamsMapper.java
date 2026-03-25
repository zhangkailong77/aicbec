package com.srwasu.module.race.dal.mysql.teams;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsIndexVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsPageReqVO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Arrays;
import java.util.List;

/**
 * 竞赛单元团队 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface TeamsMapper extends BaseMapperX<TeamsDO> {

    @Select("SELECT province,count(*) as count from race_teams where deleted=0 GROUP BY province ")
    List<TeamsIndexVO> getCount();

    default PageResult<TeamsDO> selectPage(TeamsPageReqVO reqVO) {
        PageResult<TeamsDO> teamsDOPageResult = new PageResult<>();
        if ( reqVO.getProvince()!=null){
            if (reqVO.getProvince().contains(",")){
                String[] split = reqVO.getProvince().split(",");
                //多个省份
                teamsDOPageResult = selectPage(reqVO, new LambdaQueryWrapperX<TeamsDO>()
                        .likeIfPresent(TeamsDO::getName, reqVO.getName())
                        .eqIfPresent(TeamsDO::getSchool, reqVO.getSchool()).inIfPresent(TeamsDO::getProvince, Arrays.asList(split))
                        .eqIfPresent(TeamsDO::getDegree, reqVO.getDegree())
//                    .in(TeamsDO::getProvince,reqVO.getProvince())
                        .betweenIfPresent(TeamsDO::getCreateTime, reqVO.getCreateTime())
                        .orderByDesc(TeamsDO::getId));
            }else {
                //单个省份
                teamsDOPageResult = selectPage(reqVO, new LambdaQueryWrapperX<TeamsDO>()
                        .likeIfPresent(TeamsDO::getName, reqVO.getName())
                        .eqIfPresent(TeamsDO::getSchool, reqVO.getSchool())
                        .eqIfPresent(TeamsDO::getProvince, reqVO.getProvince())
                        .eqIfPresent(TeamsDO::getDegree, reqVO.getDegree())
                        .betweenIfPresent(TeamsDO::getCreateTime, reqVO.getCreateTime())
                        .orderByDesc(TeamsDO::getId));
            }
        }else {
            //单个省份
            teamsDOPageResult = selectPage(reqVO, new LambdaQueryWrapperX<TeamsDO>()
                    .likeIfPresent(TeamsDO::getName, reqVO.getName())
                    .eqIfPresent(TeamsDO::getSchool, reqVO.getSchool())
                    .eqIfPresent(TeamsDO::getDegree, reqVO.getDegree())
                    .eqIfPresent(TeamsDO::getProvince, reqVO.getProvince())
                    .betweenIfPresent(TeamsDO::getCreateTime, reqVO.getCreateTime())
                    .orderByDesc(TeamsDO::getId));
        }

        return teamsDOPageResult;
    }

}