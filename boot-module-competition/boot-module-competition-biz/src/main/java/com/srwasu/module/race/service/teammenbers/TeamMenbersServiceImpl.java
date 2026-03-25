package com.srwasu.module.race.service.teammenbers;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamAndTeacherMenbersResVO;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersPageReqVO;
import com.srwasu.module.race.controller.admin.teammenbers.vo.TeamMenbersSaveReqVO;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import com.srwasu.module.race.dal.mysql.jury.JuryMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.teachers.TeachersMapper;
import com.srwasu.module.race.dal.mysql.teammenbers.TeamMenbersMapper;
import com.srwasu.module.race.dal.mysql.teams.TeamsMapper;
import com.srwasu.module.system.dal.dataobject.user.AdminUserDO;
import com.srwasu.module.system.dal.mysql.user.AdminUserMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 参赛队员团队关联表	 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class TeamMenbersServiceImpl implements TeamMenbersService {

    @Resource
    private TeamMenbersMapper teamMenbersMapper;

    @Resource
    private TeachersMapper teachersMapper;

    @Resource
    private SchedulesMapper schedulesMapper;

    @Resource
    private JuryMapper juryMapper;


    @Resource
    private TeamsMapper teamsMapper;

    @Resource
    private AdminUserMapper userMapper;

    @Override
    public Integer createTeamMenbers(TeamMenbersSaveReqVO createReqVO) {
        // 插入
        TeamMenbersDO teamMenbers = BeanUtils.toBean(createReqVO, TeamMenbersDO.class);
        teamMenbersMapper.insert(teamMenbers);
        // 返回
//        return teamMenbers.getId();
        return 1;
    }

    @Override
    public void updateTeamMenbers(TeamMenbersSaveReqVO updateReqVO) {
        // 校验存在
        validateTeamMenbersExists(1);
        // 更新
        TeamMenbersDO updateObj = BeanUtils.toBean(updateReqVO, TeamMenbersDO.class);
        teamMenbersMapper.updateById(updateObj);
    }

    @Override
    public void deleteTeamMenbers(Integer id) {
        // 校验存在
        validateTeamMenbersExists(id);
        // 删除
        teamMenbersMapper.deleteById(id);
    }

    private void validateTeamMenbersExists(Integer id) {
//        if (teamMenbersMapper.selectById(id) == null) {
//            throw exception(TEAM_MENBERS_NOT_EXISTS);
//        }
    }

    @Override
    public TeamMenbersDO getTeamMenbers(Integer id) {
        return teamMenbersMapper.selectById(id);
    }

    @Override
    public PageResult<TeamMenbersDO> getTeamMenbersPage(TeamMenbersPageReqVO pageReqVO) {
        return teamMenbersMapper.selectPage(pageReqVO);
    }

    /**
     * TODO
     *
     * @Description 获取当前登录人的团队信息
     * @Param id
     * @Return java.util.List<com.srwasu.module.race.controller.admin.teammenbers.vo.TeamAndTeacherMenbersReqVO>
     * @Author
     * @Date
     **/

    @Override
    public TeamAndTeacherMenbersResVO getTeamInfo(Long id) {
        TeamAndTeacherMenbersResVO menbersReqVO=new TeamAndTeacherMenbersResVO();
        //step 1:根据当前登录人userId获取团队id
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("uid",id);
        queryWrapper.eq("deleted",0);
        TeamMenbersDO selectOne = teamMenbersMapper.selectOne(queryWrapper);
        //step 2:根据当teamId获取队员
        if (!ObjectUtils.isEmpty(selectOne)){
            Integer tid = selectOne.getTid();
             TeamsDO teamsDO = teamsMapper.selectOne("id", tid);
            if (!ObjectUtils.isEmpty(teamsDO)){
                menbersReqVO.setTeamsDO(teamsDO);
            }
            if (!ObjectUtils.isEmpty(tid)){
                List<TeamMenbersDO> selectByList = teamMenbersMapper.selectList("tid", tid);
                if (!ObjectUtils.isEmpty(selectByList)){

                    //获取用户头像
                    List<AdminUserDO> userDOS = userMapper.selectBatchIds(selectByList.stream().filter(f -> !ObjectUtils.isEmpty(f.getUid())).map(TeamMenbersDO::getUid).collect(Collectors.toList()));
                    if(!ObjectUtils.isEmpty(userDOS)){
                        Map<Long,String> avatar=new HashMap<>();
                        userDOS.stream().forEach(o->{
                            avatar.put(o.getId(),ObjectUtils.isEmpty(o.getAvatar())?null:o.getAvatar());
                        });
                        selectByList.stream().forEach(f->{
                            if (avatar.containsKey(f.getUid())){
                                if (!ObjectUtils.isEmpty(avatar.get(f.getUid())));
                                f.setAvatar(avatar.get(f.getUid()));
                            }
                        });
                    }

                     menbersReqVO.setTeamMenbers(selectByList);
                }


            }
            //step 3:根据当teamId获取指导老师
            List<TeachersDO> teachersDO = teachersMapper.selectList("team_id", tid);
            if (!ObjectUtils.isEmpty(teachersDO)){
                menbersReqVO.setTeachers(teachersDO);
            }

            //step 4:根据当teamId获取竞赛信息

            List<SchedulesDO> schedulesDOList = schedulesMapper.selectList(new QueryWrapper<SchedulesDO>()
                    .eq("deleted",0)
                    .apply("date_format ({0},'%Y-%m-%d %H:%i:%S')  >= date_format (start_time,'%Y-%m-%d %H:%i:%S') ", LocalDateTime.now())
                    .apply("date_format ({0},'%Y-%m-%d %H:%i:%S')  <= date_format (end_time,'%Y-%m-%d %H:%i:%S') ", LocalDateTime.now())
                    .orderByDesc("create_time"));
            Map<Integer,Object> map=new HashMap<>();
            schedulesDOList.forEach(f->{
                List<String> list = Arrays.asList(f.getTeamIds().split(","));
                map.put(f.getId(),list);
            });
            List<Integer> ids=new ArrayList<>();
            if (!ObjectUtils.isEmpty(map)){
                map.forEach((scheduleId, o) -> {
                    List<String> teamIds= (List<String>) o;
                    if (teamIds.contains(tid+"")){
                        ids.add(scheduleId);
                    }
                });
            }

            if (!ObjectUtils.isEmpty(ids)){
                 Collections.reverse(ids);
                SchedulesDO schedulesDO = schedulesDOList.stream().filter(i -> i.getId().equals(ids.get(0))).findFirst().get();
                menbersReqVO.setSchedules(schedulesDO);
                //step 5:根据当SchedulesId获取评委信息
                String juryIds = schedulesDO.getJuryIds();
                if (!ObjectUtils.isEmpty(juryIds)){
                    List<JuryDO> juryDOS = juryMapper.selectBatchIds(Arrays.asList(juryIds.split(",")));
                    if (!ObjectUtils.isEmpty(juryDOS)){
                        menbersReqVO.setJuryInfos(juryDOS);
                    }
                }
            }
            //如果竞赛信息为空返回一个最新结束的比赛
            if (ObjectUtils.isEmpty(menbersReqVO.getSchedules())){
               SchedulesDO schedulesList = schedulesMapper.selectOne(new QueryWrapper<SchedulesDO>()
                        .eq("deleted",0)
                        .apply("date_format ({0},'%Y-%m-%d %H:%i:%S')  > date_format (end_time,'%Y-%m-%d %H:%i:%S') ", LocalDateTime.now())
                        .apply(" FIND_IN_SET({0},team_ids)",tid)
                        .orderByDesc("end_time")
                        .last(" limit 1 "));
                if (!ObjectUtils.isEmpty(schedulesList)){
                    menbersReqVO.setSchedules(schedulesList);
                }

            }
        }
        return menbersReqVO;
    }

}