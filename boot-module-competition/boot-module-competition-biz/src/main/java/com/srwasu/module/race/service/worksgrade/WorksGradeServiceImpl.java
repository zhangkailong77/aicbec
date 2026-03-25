package com.srwasu.module.race.service.worksgrade;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.dal.mysql.platformscore.PlatformScoreMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.score.ScoreMapper;
import com.srwasu.module.race.dal.mysql.works.WorksMapper;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import com.srwasu.module.race.controller.admin.worksgrade.vo.*;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 作品评分表	 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class WorksGradeServiceImpl implements WorksGradeService {

    @Resource
    private WorksGradeMapper worksGradeMapper;

    @Resource
    private WorksMapper worksMapper;

    @Resource
    private ScoreMapper scoreMapper;

    @Resource
    private SchedulesMapper schedulesMapper;

    @Resource
    private PlatformScoreMapper platformScoreMapper;


    @Override
    public Integer createWorksGrade(WorksGradeSaveReqVO createReqVO) {
        // 插入
        WorksGradeDO worksGrade = BeanUtils.toBean(createReqVO, WorksGradeDO.class);
        worksGradeMapper.insert(worksGrade);
        // 返回
        return worksGrade.getId();
    }

    @Override
    public Boolean updateWorksGrade(WorksGradeSaveReqVO updateReqVO) {
        // 校验存在
        validateWorksGradeExists(updateReqVO.getId());


        //给成绩表进行更新
        Integer teamId = updateReqVO.getTeamId();
        Integer workId = updateReqVO.getWorkId();
        //通过workId查询赛事
        WorksDO worksDO = worksMapper.selectOne(new QueryWrapper<WorksDO>().eq("id", workId).eq("team_id", teamId));
        Integer scheduleId = worksDO.getScheduleId();
        SchedulesDO schedulesDO = schedulesMapper.selectOne("id", scheduleId);
        if (LocalDateTime.now().isBefore(schedulesDO.getPendTime()) & LocalDateTime.now().isAfter(schedulesDO.getPstartTime())) {
            // 更新
            WorksGradeDO updateObj = BeanUtils.toBean(updateReqVO, WorksGradeDO.class);
            worksGradeMapper.updateById(updateObj);
            //查询该团队的本次赛事所以评委成绩
            List<WorksGradeDO> worksGradeDOS = worksGradeMapper.selectList(new QueryWrapper<WorksGradeDO>().eq("work_id", workId).eq("team_id", teamId).isNotNull("grade"));
            //选品方案得分  预选赛是 table - work =type 0

            int size = 0;
            size = worksGradeDOS.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade())).collect(Collectors.toList()).size();
            if (size > 0) {
                BigDecimal gradeDecimal = BigDecimal.ZERO;
                Optional<WorksGradeDO> gradeDO = worksGradeDOS.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 1).findAny();
                if (!gradeDO.equals(Optional.empty())) {
                    // 计算平均值
                    gradeDecimal = worksGradeDOS.stream()
                            .filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 1)
                            .map(WorksGradeDO::getGrade)
                            .reduce(BigDecimal::add)
                            .get()
                            .divide(new BigDecimal(size), 2, RoundingMode.HALF_UP) // 指定舍入模式
                            .divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP); // 指定舍入模式
                }
                Optional<WorksGradeDO> pdfScore = worksGradeDOS.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 0).findAny();
                BigDecimal pdfScoreDecimal = BigDecimal.ZERO;
                if (!pdfScore.equals(Optional.empty())) {
                    //pdf分数 选品方案得分
                    pdfScoreDecimal = worksGradeDOS.stream()
                            .filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 0)
                            .map(WorksGradeDO::getGrade)
                            .reduce(BigDecimal::add)
                            .get()
                            .divide(new BigDecimal(size), 2, RoundingMode.HALF_UP)  // 指定小数点后2位，四舍五入
                            .divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP);
                }
                ScoreDO scoreDO = scoreMapper.selectOne(new QueryWrapper<ScoreDO>().eq("team_id", teamId).eq("schedule_id", scheduleId));
                //选品方案平均得分

                //先查询基础项目分数
                List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>().eq("team_id", teamId).eq("deleted", 0).eq("schedule_id", scheduleId));
                BigDecimal avaScore = platformScoreDOS.stream().map(PlatformScoreDO::getGrade).reduce(BigDecimal::add).get();
                scoreDO.setMediaScore((gradeDecimal.add(avaScore)));
                scoreDO.setScore(pdfScoreDecimal);
                scoreDO.setTotalScore((scoreDO.getScore().add(scoreDO.getMediaScore())));
                if (worksDO.getType() == 1) {
                    //如果是总决赛 需要加媒体得分算平均分
                    List<Integer> workIds = worksMapper.selectList("schedule_id", scheduleId).stream().map(WorksDO::getId).collect(Collectors.toList());
                    List<WorksGradeDO> worksGrade = worksGradeMapper.selectList(new QueryWrapper<WorksGradeDO>().eq("type", 0).eq("team_id", teamId).in("work_id", workIds));
                    List<WorksGradeDO> mediaGrade = worksGradeMapper.selectList(new QueryWrapper<WorksGradeDO>().eq("type", 1).eq("team_id", teamId).in("work_id", workIds));
                    Optional<BigDecimal> avaScoreOption = worksGrade.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 0).map(WorksGradeDO::getGrade).findAny();
                    if (!avaScoreOption.equals(Optional.empty())) {
                        avaScore = worksGrade.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 0).map(WorksGradeDO::getGrade).reduce(BigDecimal::add).get().divide(new BigDecimal(size), 2);
                        scoreDO.setScore(avaScore.divide(new BigDecimal("2"), 2));
                    } else {
                        scoreDO.setScore(BigDecimal.ZERO);
                    }
                    gradeDecimal = mediaGrade.stream().filter(f -> !ObjectUtils.isEmpty(f.getGrade()) && f.getType() == 1).map(WorksGradeDO::getGrade).reduce(BigDecimal::add).get().divide(new BigDecimal(size), 2);
                    scoreDO.setMediaScore(gradeDecimal.divide(new BigDecimal("2"), 2));
                    scoreDO.setScore(avaScore.divide(new BigDecimal("2"), 2));
                    scoreDO.setTotalScore(scoreDO.getScore().add(scoreDO.getMediaScore()));
                }


                scoreMapper.updateById(scoreDO);
                // 预选赛得分=三个平台的总分*50%+选品方案的平均分*50%
                // 决赛得分=直播视频的平均分*50%+选品方案的平均分*50%
                return true;
            }
        }else {
            return false;
        }
        return null;
    }

    @Override
    public void deleteWorksGrade(Integer id) {
        // 校验存在
        validateWorksGradeExists(id);
        // 删除
        worksGradeMapper.deleteById(id);
    }

    private void validateWorksGradeExists(Integer id) {
        if (worksGradeMapper.selectById(id) == null) {
            throw exception(WORKS_GRADE_NOT_EXISTS);
        }
    }

    @Override
    public WorksGradeDO getWorksGrade(Integer id) {
        return worksGradeMapper.selectById(id);
    }

    @Override
    public PageResult<WorksGradeDO> getWorksGradePage(WorksGradePageReqVO pageReqVO) {
        //过滤一下没有完赛的团队的作品
        Integer scheduleId = pageReqVO.getScheduleId();
        SchedulesDO schedulesDOS = schedulesMapper.selectOne("id", scheduleId);
        System.out.println("schedulesDOS: " + schedulesDOS);
        List<String> teamIdList = Arrays.asList(schedulesDOS.getTeamIds().split(","));
        //先去查询所有团队的平台操作是否完赛
        // List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new QueryWrapper<PlatformScoreDO>().eq("schedule_id", scheduleId).eq("status", 1).in("team_id", teamIdList));
        // System.out.println("platformScoreDOS: " + platformScoreDOS);

        // 显示所有作品列表
        // Set<Integer> plateSet=platformScoreDOS.stream().map(PlatformScoreDO::getTeamId).collect(Collectors.toSet());
        // List<WorksDO> worksPdf = worksMapper.selectList(new QueryWrapper<WorksDO>().eq("schedule_id", scheduleId).eq("status", 1).eq("type",schedulesDOS.getType()).in("team_id", teamIdList));
        List<WorksDO> worksPdf = worksMapper.selectList(new QueryWrapper<WorksDO>().eq("schedule_id", scheduleId).eq("status", 1).in("team_id", teamIdList));
        System.out.println("worksPdf: " + worksPdf);
        if (!ObjectUtils.isEmpty(worksPdf)){
            // Set<Integer> result=new HashSet<>();
            // Set<Integer> worksPdfSet=worksPdf.stream().map(WorksDO::getTeamId).collect(Collectors.toSet());
            // result.clear();
            // worksPdfSet.forEach(o->{
            //     if (plateSet.contains(o)){
            //         result.add(o);
            //     }
            // });
            List<WorksDO> worksDOList = worksMapper.selectList("schedule_id", scheduleId);
            if (!ObjectUtils.isEmpty(worksDOList)){
                QueryWrapper queryWrapper=new QueryWrapper();
                // queryWrapper.in("team_id",result);
                queryWrapper.in("team_id",teamIdList);
                queryWrapper.in("jury_id",pageReqVO.getJuryId());
                if (!ObjectUtils.isEmpty(pageReqVO.getType())){
                    queryWrapper.eq("type",pageReqVO.getType());
                }
                // if (schedulesDOS.getType()==1){
                //     queryWrapper.eq("type",1);
                // }
                queryWrapper.in("work_id",worksDOList.stream().map(WorksDO::getId).collect(Collectors.toList()));
                PageParam param=new PageParam();
                param.setPageNo(pageReqVO.getPageNo());
                param.setPageSize(pageReqVO.getPageSize());
                return  worksGradeMapper.selectPage(param,queryWrapper);
            }
        }
        // if (schedulesDOS.getType()==1){
        //
        //     Set<Integer> plateSet=platformScoreDOS.stream().map(PlatformScoreDO::getTeamId).collect(Collectors.toSet());
        //     List<WorksDO> worksPdf = worksMapper.selectList(new QueryWrapper<WorksDO>().eq("schedule_id", scheduleId).eq("status", 1).eq("type",1).in("team_id", teamIdList));
        //     if (!ObjectUtils.isEmpty(worksPdf)){
        //         Set<Integer> result=new HashSet<>();
        //         Set<Integer> worksPdfSet=worksPdf.stream().map(WorksDO::getTeamId).collect(Collectors.toSet());
        //         result.clear();
        //         worksPdfSet.forEach(o->{
        //             if (plateSet.contains(o)){
        //                 result.add(o);
        //             }
        //         });
        //         List<WorksDO> worksDOList = worksMapper.selectList("schedule_id", scheduleId);
        //         if (!ObjectUtils.isEmpty(worksDOList)){
        //             QueryWrapper queryWrapper=new QueryWrapper();
        //             queryWrapper.in("team_id",result);
        //             queryWrapper.in("jury_id",pageReqVO.getJuryId());
        //            if (!ObjectUtils.isEmpty(pageReqVO.getType())){
        //                queryWrapper.eq("type",pageReqVO.getType());
        //            }
        //             // if (schedulesDOS.getType()==1){
        //             //     queryWrapper.eq("type",1);
        //             // }
        //             queryWrapper.in("work_id",worksDOList.stream().map(WorksDO::getId).collect(Collectors.toList()));
        //             PageParam param=new PageParam();
        //             param.setPageNo(pageReqVO.getPageNo());
        //             param.setPageSize(pageReqVO.getPageSize());
        //             return  worksGradeMapper.selectPage(param,queryWrapper);
        //         }
        //     }
        // }
        // if (!ObjectUtils.isEmpty(platformScoreDOS)){
        //     Set<Integer> plateSet=platformScoreDOS.stream().map(PlatformScoreDO::getTeamId).collect(Collectors.toSet());
        //     //直播作品
        //     List<WorksDO> worksDOS = worksMapper.selectList(new QueryWrapper<WorksDO>().eq("schedule_id", scheduleId).eq("status", 1).eq("type",0).in("team_id", teamIdList));
        //     if ((!ObjectUtils.isEmpty(worksDOS) && !ObjectUtils.isEmpty(platformScoreDOS)) ){
        //         Set<Integer> worksSet=worksDOS.stream().map(WorksDO::getTeamId).collect(Collectors.toSet());
        //         Set<Integer> resultTeamIds=new HashSet<>();
        //         Set<Integer> result=new HashSet<>();
        //         worksSet.forEach(o->{
        //             if (plateSet.contains(o)){
        //                 resultTeamIds.add(o);
        //                 result.add(o);
        //             }
        //         });
        //         //如果是决赛单独判断一下
        //         if (schedulesDOS.getType()==1){
        //             List<WorksDO> worksPdf = worksMapper.selectList(new QueryWrapper<WorksDO>().eq("schedule_id", scheduleId).eq("status", 1).eq("type",1).in("team_id", teamIdList));
        //             if (!ObjectUtils.isEmpty(worksPdf)){
        //                 Set<Integer> worksPdfSet=worksPdf.stream().map(WorksDO::getTeamId).collect(Collectors.toSet());
        //                 result.clear();
        //                 worksPdfSet.forEach(o->{
        //                     if (resultTeamIds.contains(o)){
        //                         result.add(o);
        //                     }
        //                 });
        //             }
        //
        //         }
        //
        //         //查询竞赛id的所以workId
        //         List<WorksDO> worksDOList = worksMapper.selectList("schedule_id", scheduleId);
        //         if (!ObjectUtils.isEmpty(worksDOList)){
        //             QueryWrapper queryWrapper=new QueryWrapper();
        //             queryWrapper.in("team_id",result);
        //            queryWrapper.in("jury_id",pageReqVO.getJuryId());
        //            if (!ObjectUtils.isEmpty(pageReqVO.getType())){
        //                queryWrapper.eq("type",pageReqVO.getType());
        //            }
        //             // if (schedulesDOS.getType()==1){
        //             //     queryWrapper.eq("type",1);
        //             // }
        //             queryWrapper.in("work_id",worksDOList.stream().map(WorksDO::getId).collect(Collectors.toList()));
        //             PageParam param=new PageParam();
        //             param.setPageNo(pageReqVO.getPageNo());
        //             param.setPageSize(pageReqVO.getPageSize());
        //             return  worksGradeMapper.selectPage(param,queryWrapper);
        //         }
        //
        //
        //     }
        // }

      return  null;
    }

    @Override
    public PageResult<WorksGradeDO> getTeamsWorksGradePage(WorksGradePageReqVO pageReqVO) {
        QueryWrapper queryWrapper=new QueryWrapper();


        WorksDO worksDO=worksMapper.selectOne("schedule_id",pageReqVO.getScheduleId(),"team_id",pageReqVO.getTeamId());
        if (worksDO!=null) {
            queryWrapper.in("work_id", worksDO.getId());
            PageParam param=new PageParam();
            param.setPageNo(pageReqVO.getPageNo());
            param.setPageSize(pageReqVO.getPageSize());
            return  worksGradeMapper.selectPage(param,queryWrapper);
        }

        return null;

    }

}