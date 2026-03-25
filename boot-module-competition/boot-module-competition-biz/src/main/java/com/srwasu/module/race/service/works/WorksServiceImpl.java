package com.srwasu.module.race.service.works;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.dal.mysql.group.GroupMapper;
import com.srwasu.module.race.dal.mysql.jury.JuryMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.score.ScoreMapper;
import com.srwasu.module.race.dal.mysql.teams.TeamsMapper;
import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import com.srwasu.module.race.controller.admin.works.vo.*;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.race.dal.mysql.works.WorksMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 作品 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class WorksServiceImpl implements WorksService {

    @Resource
    private WorksMapper worksMapper;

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

    @Resource
    private GroupMapper groupMapper;



    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createWorks(WorksSaveReqVO createReqVO) {
        // 插入
        WorksDO works = BeanUtils.toBean(createReqVO, WorksDO.class);
        WorksPageReqVO reqVO = BeanUtils.toBean(createReqVO, WorksPageReqVO.class);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        // 查询作品是否存在
        System.out.println("测试0：" + reqVO);
        PageResult<WorksDO> result = worksMapper.selectPage(reqVO);
        System.out.println("测试1：" +  result);
        if (ObjectUtils.isEmpty(result.getList())) {
            // 如果作品不存在就插入数据
            worksMapper.insert(works);
            //上传作品同时生成作品评分记录
            //获取所以评委

            //step 4:根据当scheduleId获取竞赛信息
            QueryWrapper queryWrapper = new QueryWrapper();
            queryWrapper.like("id", works.getScheduleId());
            SchedulesDO schedulesDO = schedulesMapper.selectOne(queryWrapper);
            System.out.println("测试1.1: " + schedulesDO);
            if (!ObjectUtils.isEmpty(schedulesDO)) {
                //step 5:根据当SchedulesId获取评委信息
                String juryIds = schedulesDO.getJuryIds();
                Integer teamId = createReqVO.getTeamId();
                System.out.println("测试1.2: " + juryIds);
                if (!ObjectUtils.isEmpty(juryIds)) {
                    //根据赛事id和团队id获取评委分组
                    GroupDO groupDO = groupMapper.selectOne(new QueryWrapper<GroupDO>().eq("s_id", works.getScheduleId()).eq("deleted", 0).apply("FIND_IN_SET({0}, t_ids)", teamId));
                    System.out.println("测试1.3: " + groupDO);
                    if (!ObjectUtils.isEmpty(groupDO.getJIds())) {
                        List<JuryDO> juryDOS = juryMapper.selectBatchIds(Arrays.asList(groupDO.getJIds().split(",")));
                        juryDOS.stream().forEach(f -> {
                            WorksGradeDO worksGradeDO = new WorksGradeDO();
                            worksGradeDO.setTeamId(createReqVO.getTeamId());
                            worksGradeDO.setWorkId(works.getId());
                            worksGradeDO.setType(works.getType());
                            worksGradeDO.setJuryId(f.getId());
                            worksGradeDO.setUrl(createReqVO.getUrl());
                            worksGradeDO.setName(createReqVO.getName());
                            worksGradeDO.setTeamName(teamsMapper.selectById(createReqVO.getTeamId()).getName());
                            worksGradeMapper.insert(worksGradeDO);
                        });
                    }
                }
            }
            //上传作品同时生成成绩记录
            QueryWrapper ScoreDOWrapper=new QueryWrapper();
            ScoreDOWrapper.eq("schedule_id",createReqVO.getScheduleId());
            ScoreDOWrapper.eq("team_id",createReqVO.getTeamId());
            List<ScoreDO> list = scoreMapper.selectList(ScoreDOWrapper);
            if (ObjectUtils.isEmpty(list)){
                //上传作品同时生成成绩记录
                ScoreDO scoreDO=new ScoreDO();
                scoreDO.setTeamId(Long.valueOf(createReqVO.getTeamId()));
                scoreDO.setScheduleId(createReqVO.getScheduleId());
                scoreMapper.insert(scoreDO);
            }

            // 返回
            return works.getId();
        }
        return null;
    }

    @Override
    public void updateWorks(WorksSaveReqVO updateReqVO) {
        // 校验存在
        validateWorksExists(updateReqVO.getId());
        // 更新
        WorksDO updateObj = BeanUtils.toBean(updateReqVO, WorksDO.class);
        worksMapper.updateById(updateObj);
    }

    @Override
    public void deleteWorks(Integer id) {
        // 校验存在
        validateWorksExists(id);
        // 删除
        worksMapper.deleteById(id);
    }

    private void validateWorksExists(Integer id) {
        if (worksMapper.selectById(id) == null) {
            throw exception(WORKS_NOT_EXISTS);
        }
    }

    @Override
    public WorksDO getWorks(Integer id) {
        return worksMapper.selectById(id);
    }

    @Override
    public PageResult<WorksDO> getWorksPage(WorksPageReqVO pageReqVO) {
        PageResult<WorksDO> worksDOPageResult = worksMapper.selectPage(pageReqVO);
        if (!ObjectUtils.isEmpty(worksDOPageResult.getList())){
            worksDOPageResult.getList().stream().forEach(f->{

                f.setTeamName(teamsMapper.selectOne("id",f.getTeamId()).getName());
            });
        }
        return worksDOPageResult;
    }

}