package com.srwasu.module.infra.job.job;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.quartz.core.handler.JobHandler;
import com.srwasu.framework.tenant.core.aop.TenantIgnore;
import com.srwasu.module.race.controller.admin.platformscore.vo.PlatformScoreSaveReqVO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.dal.mysql.platformscore.PlatformScoreMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.score.ScoreMapper;
import com.srwasu.module.race.dal.mysql.teammenbers.TeamMenbersMapper;
import com.srwasu.module.race.dal.mysql.works.WorksMapper;
import com.srwasu.module.race.service.platformscore.PlatformScoreServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 平台分数结算定时任务
 *
 * @author j-sentinel
 */
@Slf4j
@Component
public class PlatformScoreJob implements JobHandler {

    @Resource
    private PlatformScoreMapper platformScoreMapper;

    @Resource
    private WorksMapper worksMapper;
    @Resource
    private TeamMenbersMapper teamMenbersMapper;

    @Resource
    private ScoreMapper scoreMapper;
    @Resource
    private SchedulesMapper schedulesMapper;

    @Resource
    private PlatformScoreServiceImpl platformScoreServiceImpl;
    @Override
    @TenantIgnore
    public String execute(String param) {
        //获取当天结束的的比赛，进行结算分数
        // 获取当天日期
        LocalDate today = LocalDate.now();
        // 获取当天的开始时间和结束时间
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atStartOfDay().plusDays(1).minusSeconds(1);
        // 构建查询条件
        LambdaQueryWrapperX<SchedulesDO> queryWrapper = new LambdaQueryWrapperX<>();
        queryWrapper.ge(SchedulesDO::getEndTime, startOfDay);
        queryWrapper.lt(SchedulesDO::getEndTime, endOfDay);
        // 执行查询
        List<SchedulesDO> todayMatches = schedulesMapper.selectList(queryWrapper);
        todayMatches.forEach(schedulesDO -> {
            log.info("[execute][分数定时任务开始计算，当前为赛程：  --({})-- ]", schedulesDO.getName());
            String teamIds = schedulesDO.getTeamIds();
            List<Integer> teamIdList = Arrays.stream(teamIds.split(","))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
            teamIdList.forEach(tid ->{
                //执行算分逻辑
                try {
                    PlatformScoreSaveReqVO platformScoreSaveReqVO=new PlatformScoreSaveReqVO();
                    platformScoreSaveReqVO.setScheduleId(schedulesDO.getId());
                    platformScoreSaveReqVO.setTeamId(tid);
                    //根据id
                    //考虑这个队长可能没有进行过比赛
                    TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getTid, tid));
                    Long creatorId= Long.valueOf(teamMenbersDO.getUid());
                    BigDecimal decimal = platformScoreServiceImpl.culGrade1(platformScoreSaveReqVO,creatorId,schedulesDO);
                    if (decimal.compareTo(BigDecimal.ZERO)!=0){
                        platformScoreMapper.update(new UpdateWrapper<PlatformScoreDO>().set("status",1).eq("schedule_id",schedulesDO.getId()).eq("team_id", tid));
                        //更新选品方案
                        worksMapper.update(new UpdateWrapper<WorksDO>().set("status",1).eq("schedule_id",schedulesDO.getId()).eq("team_id", tid));
                        //更新基础模块总分数
                        ScoreDO scoreDO = scoreMapper.selectOne(new QueryWrapper<ScoreDO>().eq("schedule_id", schedulesDO.getId()).eq("team_id", tid));
                        scoreDO.setTotalScore(decimal.multiply(new BigDecimal("0.5")));
                        scoreDO.setMediaScore(decimal.multiply(new BigDecimal("0.5")));
                        scoreMapper.updateById(scoreDO);
                    }
                    log.info("[execute][定时任务计算队长账号 --({})-- 成功]", teamMenbersDO.getPhone());
                }catch (Exception e){
                    e.printStackTrace();
                }
            });


        });
        return "定时任务执行完毕";
    }

}
