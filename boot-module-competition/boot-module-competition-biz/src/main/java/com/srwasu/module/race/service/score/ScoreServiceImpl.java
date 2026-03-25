package com.srwasu.module.race.service.score;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.dal.mysql.jury.JuryMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.teams.TeamsMapper;
import com.srwasu.module.race.dal.mysql.works.WorksMapper;
import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.IntStream;

import com.srwasu.module.race.controller.admin.score.vo.*;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.race.dal.mysql.score.ScoreMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 竞赛成绩 Service 实现类
 *
 * @author 管理员账号
 */
@Service
@Validated
public class ScoreServiceImpl implements ScoreService {

    @Resource
    private ScoreMapper scoreMapper;

    @Resource
    private WorksGradeMapper worksGradeMapper;



    @Resource
    private JuryMapper juryMapper;

    @Resource
    private SchedulesMapper schedulesMapper;

    @Resource
    private TeamsMapper teamsMapper;

    @Override
    public Long createScore(ScoreSaveReqVO createReqVO) {
        // 插入
        ScoreDO score = BeanUtils.toBean(createReqVO, ScoreDO.class);
        scoreMapper.insert(score);

        //上传作品同时生成作品评分记录
        //获取所以评委



        // 返回
        return score.getId();
    }

    @Override
    public void updateScore(ScoreSaveReqVO updateReqVO) {
        // 校验存在
        validateScoreExists(updateReqVO.getId());
        // 更新
        ScoreDO updateObj = BeanUtils.toBean(updateReqVO, ScoreDO.class);
        scoreMapper.updateById(updateObj);
    }

    @Override
    public void deleteScore(Long id) {
        // 校验存在
        validateScoreExists(id);
        // 删除
        scoreMapper.deleteById(id);
    }

    private void validateScoreExists(Long id) {
//        if (scoreMapper.selectById(id) == null) {
//            throw exception(SCORE_NOT_EXISTS);
//        }
    }

    @Override
    public ScoreDO getScore(Long id,Long scheduleId) {
        //评委评分结束时间大于当前时间不允许查看成绩
        SchedulesDO schedulesDO = schedulesMapper.selectOne("id", scheduleId);
        LocalDateTime pendTime = schedulesDO.getPendTime();
        if (!pendTime.isBefore(LocalDateTime.now())){
            return  null;
        }
        QueryWrapper queryWrapper=new QueryWrapper();
        queryWrapper.eq("team_id",id);
        queryWrapper.eq("schedule_id",scheduleId);
        ScoreDO scoreDO = scoreMapper.selectOne(queryWrapper);
        QueryWrapper queryWrapperAll=new QueryWrapper();
        queryWrapperAll.eq("schedule_id",scheduleId);
        queryWrapperAll.orderByDesc("total_score");
        List<ScoreDO> list = scoreMapper.selectList(queryWrapperAll);
        if(ObjectUtils.isEmpty(list)){
            return null;
        }
        //判断是第几名
        int rank =0;
         OptionalInt score = IntStream.range(0, list.size()).filter(f -> list.get(f).getTeamId().equals((id))).findFirst();
         if (!score.equals(OptionalInt.empty())){
               rank =score.getAsInt();
             scoreDO.setRanking(rank+1);

             scoreDO.setPrize(this.culPrice(rank,list.size()));
         }else {
             return  null;
         }


        return scoreDO;
    }

    private String culPrice(int rank, int size) {
        int firstPrize = (int) Math.floor(size * 0.25);
        int secondPrize = (int) Math.floor(size * 0.50) - firstPrize;
        int thirdPrize = (int) Math.floor(size * 0.75) - firstPrize - secondPrize;

        // 根据排名返回相应奖项
        if (rank <= firstPrize) {
            return "一等奖";
        } else if (rank <= firstPrize + secondPrize) {
            return "二等奖";
        } else if (rank <= firstPrize + secondPrize + thirdPrize) {
            return "三等奖";
        } else {
            return "参与奖";
        }
    }


    @Override
    public PageResult<ScoreDO> getScorePage(ScorePageReqVO pageReqVO) {
        return scoreMapper.selectPage(pageReqVO);
    }

}