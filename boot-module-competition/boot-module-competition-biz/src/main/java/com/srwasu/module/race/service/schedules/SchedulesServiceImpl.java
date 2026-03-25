package com.srwasu.module.race.service.schedules;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.race.controller.admin.schedules.vo.*;
import com.srwasu.module.race.dal.dataobject.counts.CountsDO;
import com.srwasu.module.race.dal.dataobject.group.GroupDO;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.dal.mysql.counts.CountsMapper;
import com.srwasu.module.race.dal.mysql.group.GroupMapper;
import com.srwasu.module.race.dal.mysql.jury.JuryMapper;
import com.srwasu.module.race.dal.mysql.platformscore.PlatformScoreMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.score.ScoreMapper;
import com.srwasu.module.race.dal.mysql.teammenbers.TeamMenbersMapper;
import com.srwasu.module.race.dal.mysql.teams.TeamsMapper;
import com.srwasu.module.race.dal.mysql.works.WorksMapper;
import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;
import com.srwasu.module.race.service.worksgrade.WorksGradeService;
import com.srwasu.module.system.dal.dataobject.user.AdminUserDO;
import com.srwasu.module.system.dal.mysql.user.AdminUserMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 赛程 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class SchedulesServiceImpl implements SchedulesService {

    @Resource
    private SchedulesMapper schedulesMapper;
    @Resource
    private TeamsMapper teamsMapper;
    @Resource
    private TeamMenbersMapper teamMenbersMapper;
    @Resource
    private PlatformScoreMapper platformScoreMapper;
    @Resource
    private WorksGradeMapper worksGradeMapper;
    @Resource
    private WorksMapper worksMapper;
    @Resource
    private JuryMapper juryMapper;
    @Resource
    private AdminUserMapper userMapper;
    @Resource
    private CountsMapper countsMapper;
    @Resource
    private ScoreMapper scoreMapper;
    @Resource
    private GroupMapper groupMapper;


    @Override
    public boolean isExists(Integer jId, Integer sId) {
        WorksGradeDO worksGradeDO = worksGradeMapper.selectOne(new LambdaQueryWrapperX<WorksGradeDO>().eq(WorksGradeDO::getJuryId, jId).last(" limit 1"));
        if (worksGradeDO != null) {
            Integer workId = worksGradeDO.getWorkId();
            WorksDO worksDO = worksMapper.selectById(workId);
            if (worksDO.getScheduleId().equals(sId)) {
                //存在关联分数信息
                return false;
            }
        } else {
            return true;
        }
        return true;
    }

    @Override
    public boolean isExists1(Integer jId, Integer sId) {
        List<WorksGradeDO> worksGradeDOS = worksGradeMapper.selectB(sId, jId);
        if (worksGradeDOS.size() != 0) {
            //存在关联分数信息
            return false;
        }
        return true;
    }

    @Override
    public List<TeamsDO> getP() {
        List<TeamsDO> distinct_province = teamsMapper.selectList(new QueryWrapperX<TeamsDO>().select("DISTINCT province"));
        return distinct_province;
    }

    @Override
    public Boolean updateDetailList(getDetailRespVO getDetailResp) {
        List<WorksGradeDO> worksGradeDOList = getDetailResp.getWorksGradeDOList();

        worksGradeMapper.updateBatch(worksGradeDOList);
        WorksGradeDO worksGradeDO = worksGradeDOList.get(0);
        Integer workId = worksGradeDO.getWorkId();
        WorksDO worksDO = worksMapper.selectOne(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getId, workId).last(" limit 1"));
        //修改计分表
        ScoreDO scoreDO = scoreMapper.selectOne(new QueryWrapper<ScoreDO>().eq("team_id", worksGradeDO.getTeamId()).eq("schedule_id", worksDO.getScheduleId()));

        // 作品平均分
        List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, worksDO.getScheduleId()).eq(WorksDO::getType, 0));
        List<WorksGradeDO> worksGradeDOS = worksGradeMapper.selectPdf(worksDO.getScheduleId(), worksDO.getTeamId());
        BigDecimal wg = worksDOS.stream()
                .map(worksDO1 -> worksGradeDOS
                        .stream()
                        .map(WorksGradeDO::getGrade)
                        .filter(Objects::nonNull)
                        .reduce(BigDecimal.ZERO, BigDecimal::add))
                .findFirst()
                .orElse(BigDecimal.ZERO);
        // 计算平均值
        if (worksGradeDOS.isEmpty()) {
            wg = BigDecimal.ZERO;
        } else {
            wg = wg.divide(BigDecimal.valueOf(worksGradeDOS.size()), 2, RoundingMode.HALF_UP);
        }
        BigDecimal bigDecimal = wg.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP);
        scoreDO.setScore(bigDecimal);
        scoreDO.setTotalScore(bigDecimal.add(scoreDO.getMediaScore()));
        scoreMapper.updateById(scoreDO);
        return true;
    }

    @Override
    public List<Map<String, Long>> getIndexAll() {
        List<Map<String, Long>> list = new ArrayList<>();
        Map<String, Long> m1 = new HashMap<>();
        Map<String, Long> m2 = new HashMap<>();
        Map<String, Long> m3 = new HashMap<>();
        Map<String, Long> m4 = new HashMap<>();
        Map<String, Long> m5 = new HashMap<>();
        Map<String, Long> m6 = new HashMap<>();
        Map<String, Long> m7 = new HashMap<>();
        Map<String, Long> m8 = new HashMap<>();
        //赛程数量
        int size = schedulesMapper.selectList().size();
        m1.put("0", (long) size);
        //参赛院校数量
        Long distinctSchool = teamsMapper.selectCount(new QueryWrapperX<TeamsDO>().select("DISTINCT school"));
        m2.put("1", distinctSchool);
        //评委数量
        Long aLong = juryMapper.selectCount();
        m3.put("2", aLong);
        //团队数量
        Long aLong1 = teamsMapper.selectCount();
        m4.put("3", aLong1);
        //总参赛人数
        Long distinctPhone = teamMenbersMapper.selectCount(new QueryWrapperX<TeamMenbersDO>().select("DISTINCT phone"));
        m5.put("4", distinctPhone);
        //累计方案作品个数
        Long aLong2 = worksMapper.selectCount(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getType, 0));
        m6.put("5", aLong2);
        //累计直播作品数量
        Long aLong3 = worksMapper.selectCount(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getType, 1));
        m7.put("6", aLong3);
        //竞赛训练总人次数
        Long distinctAccount = countsMapper.selectCount(new QueryWrapperX<CountsDO>().select("DISTINCT acount"));
        m8.put("7", distinctAccount);
        list.add(m1);
        list.add(m2);
        list.add(m3);
        list.add(m4);
        list.add(m5);
        list.add(m6);
        list.add(m7);
        list.add(m8);
        return list;
    }

    @Override
    public List<getGradingProgressListVO> getGradingProgressList(Integer id) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        String juryIds = schedulesDO.getJuryIds();
        String[] split = juryIds.split(",");
        List<JuryDO> juryDOS = juryMapper.selectBatchIds(Arrays.asList(split));
        List<getGradingProgressListVO> getGradingProgressListVOList = new ArrayList<>();
        juryDOS.forEach(juryDO -> {
            Integer uid = juryDO.getUid();
            //评委姓名
            String nickname = userMapper.selectById(uid).getNickname();
            //进度百分比
            List<WorksGradeDO> worksGradeDOS = worksGradeMapper.getA(schedulesDO.getId(), juryDO.getId());
            long count = worksGradeDOS.stream()
                    .filter(worksGradeDO -> worksGradeDO.getGrade() != null)
                    .count();
            getGradingProgressListVO g1 = new getGradingProgressListVO();
            g1.setNickname(nickname);
            g1.setPresent(BigDecimal.ZERO);
            // 计算grade不为空的对象占比，并使用BigDecimal表示
            if (!ObjectUtils.isEmpty(worksGradeDOS)) {
                double completionRate = (double) count / worksGradeDOS.size() * 100;
                if (!ObjectUtils.isEmpty(completionRate)) {
                    g1.setPresent(BigDecimal.valueOf(completionRate));
                }
            }

            getGradingProgressListVOList.add(g1);
        });

        return getGradingProgressListVOList;
    }

    @Override
    public PageResult<getListRespVO> select(Integer id, Integer pageSize, Integer pageIndex) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        if (schedulesDO.getType() == 0) {
            return getListPage(id, pageSize, pageIndex);
        } else {
            return getListPageZ(id, pageSize, pageIndex);
        }
    }

    @Override
    public PageResult<getDetailRespVO> select11(Integer id, Integer pageSize, Integer pageIndex) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        if (schedulesDO.getType() == 0) {
            return getDetailListPage(id, pageSize, pageIndex);
        } else {
            return getDetailListPageZ(id, pageSize, pageIndex);
        }
    }

    @Override
    public PageResult<getListRespVO> getListPage(Integer id, Integer pageSize, Integer pageIndex) {
        //获取赛程信息
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        Long aLong = worksMapper.selectCount(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()));
//        if (aLong==0){
//            throw exception(RACE_NOT);
//        }
        String[] teamIds = schedulesDO.getTeamIds().split(",");
        List<getListRespVO> respVOList = new ArrayList<>();

        List<TeamsDO> teamsDOS = teamsMapper.selectBatchIds(Arrays.asList(teamIds));
        teamsDOS.forEach(teamsDO -> {
            getListRespVO getListRespVO = BeanUtils.toBean(teamsDO, getListRespVO.class);
            // 平台分
            List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new LambdaQueryWrapperX<PlatformScoreDO>()
                    .eq(PlatformScoreDO::getTeamId, teamsDO.getId())
                    .eq(PlatformScoreDO::getScheduleId, schedulesDO.getId()));
            BigDecimal sum = platformScoreDOS.stream()
                    .map(PlatformScoreDO::getGrade)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal averageGrade = sum.add(BigDecimal.ZERO);
            // 将分数总和乘以50%
            getListRespVO.setCount1(sum);

            // 作品平均分
            List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()).eq(WorksDO::getType, 0));

            List<WorksGradeDO> worksGradeDOS = worksGradeMapper.selectPdf(schedulesDO.getId(), teamsDO.getId());
            BigDecimal wg = worksDOS.stream()
                    .map(worksDO -> worksGradeDOS
                            .stream()
                            .map(WorksGradeDO::getGrade)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add))
                    .findFirst()
                    .orElse(BigDecimal.ZERO);
            // 计算平均值
            if (worksGradeDOS.isEmpty()) {
                wg = BigDecimal.ZERO;
            } else {
                wg = wg.divide(BigDecimal.valueOf(worksGradeDOS.size()), 2, RoundingMode.HALF_UP);
            }
            getListRespVO.setCount2(wg);
            // 最终平均分
            BigDecimal average = averageGrade.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP).add(wg.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP));
//                BigDecimal average = averageGrade.add(wg);
            getListRespVO.setCount3(average);

            respVOList.add(getListRespVO);
        });
        // MyBatis Plus 查询
        PageParam pageParam = new PageParam();
        pageParam.setPageSize(pageSize);
        pageParam.setPageNo(pageIndex);
        IPage<getListRespVO> mpPage = MyBatisUtils.buildPage(pageParam);
        List<getListRespVO> collect = respVOList.stream().sorted(Comparator.comparing(getListRespVO::getCount3).reversed()).collect(Collectors.toList());
        List<getListRespVO> respVOList1 = paginateList(collect, pageSize, pageIndex);
        mpPage.setRecords(respVOList1);
        mpPage.setTotal(respVOList.size());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    @Override
    public PageResult<getListRespVO> getListPageZ(Integer id, Integer pageSize, Integer pageIndex) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        //暂无作品评分，没有成绩信息
        Long worksCount = worksMapper.selectCount(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()));
//        if (worksCount == 0) {
//            throw exception(RACE_NOT);
//        }
        String[] teamIds = schedulesDO.getTeamIds().split(",");
        List<getListRespVO> respVOList = new ArrayList<>();

        List<TeamsDO> teamsDOS = teamsMapper.selectBatchIds(Arrays.asList(teamIds));
        teamsDOS.forEach(teamsDO -> {
            getListRespVO getListRespVO = BeanUtils.toBean(teamsDO, getListRespVO.class);
            // 平台平均分
//            BigDecimal tgrade = BigDecimal.ZERO;
//            PlatformScoreDO platformScoreDOS = platformScoreMapper.selectOne(new LambdaQueryWrapperX<PlatformScoreDO>()
//                    .eq(PlatformScoreDO::getTeamId, teamsDO.getId()).eq(PlatformScoreDO::getScheduleId, schedulesDO.getId()));
//            if (platformScoreDOS != null) {
//                tgrade = platformScoreDOS.getGrade();
//            }
            // MP4 平均分
            List<WorksDO> worksDOS1 = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()).eq(WorksDO::getType, 1));
            BigDecimal MP4 = BigDecimal.ZERO;
            if (!worksDOS1.isEmpty()) {
                List<WorksGradeDO> worksGradeDOList = worksGradeMapper.selectT(schedulesDO.getId(), teamsDO.getId());
                List<BigDecimal> grades = worksGradeDOList.stream()
                        .map(WorksGradeDO::getGrade)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());

                if (!grades.isEmpty()) {
                    BigDecimal sum = grades.stream()
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    MP4 = sum.divide(BigDecimal.valueOf(grades.size()), 2, RoundingMode.HALF_UP);
                } else {
                    MP4 = BigDecimal.ZERO;
                }
            }
            // 计算平均值
//            BigDecimal averageGrade = tgrade.add(MP4).divide(new BigDecimal(2), 2, RoundingMode.HALF_UP);
//            getListRespVO.setCount1(MP4.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP));
            getListRespVO.setCount1(MP4);
            // 作品平均分
            List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>()
                    .eq(WorksDO::getScheduleId, schedulesDO.getId())
                    .eq(WorksDO::getType, 0));
            BigDecimal wg = BigDecimal.ZERO;
            if (worksDOS.isEmpty()) {
                getListRespVO.setCount2(BigDecimal.ZERO);
            } else {
                List<WorksGradeDO> worksGradeDOList1 = worksGradeMapper.selectPdf(schedulesDO.getId(), teamsDO.getId());
                List<BigDecimal> grades1 = worksGradeDOList1.stream()
                        .map(WorksGradeDO::getGrade)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                // 计算平均值
                if (grades1.isEmpty()) {
                    wg = BigDecimal.ZERO;
                } else {
                    BigDecimal sum1 = grades1.stream()
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    wg = sum1.divide(BigDecimal.valueOf(grades1.size()), 2, RoundingMode.HALF_UP);
                }
//                getListRespVO.setCount2(wg.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP));
                getListRespVO.setCount2(wg);
            }
            //最终平均分
            if (MP4.equals(BigDecimal.ZERO) && wg.equals(BigDecimal.ZERO)) {
                getListRespVO.setCount3(BigDecimal.ZERO);
            } else {
                getListRespVO.setCount3(MP4.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP).add(wg.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP)));
            }
            respVOList.add(getListRespVO);
        });

        // MyBatis Plus 查询
        PageParam pageParam = new PageParam();
        pageParam.setPageSize(pageSize);
        pageParam.setPageNo(pageIndex);
        IPage<getListRespVO> mpPage = MyBatisUtils.buildPage(pageParam);
        List<getListRespVO> collect = respVOList.stream().sorted(Comparator.comparing(getListRespVO::getCount3).reversed()).collect(Collectors.toList());
        List<getListRespVO> respVOList1 = paginateList(collect, pageSize, pageIndex);
        mpPage.setRecords(respVOList1);
        mpPage.setTotal(respVOList.size());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    @Override
    public PageResult<getDetailRespVO> getDetailListPage(Integer id, Integer pageSize, Integer pageIndex) {
        //获取赛程信息
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        String[] teamIds = schedulesDO.getTeamIds().split(",");
        List<getDetailRespVO> respVOList = new ArrayList<>();
        List<TeamsDO> teamsDOS = teamsMapper.selectBatchIds(Arrays.asList(teamIds));
        teamsDOS.forEach(teamsDO -> {
            getDetailRespVO getListRespVO = BeanUtils.toBean(teamsDO, getDetailRespVO.class);
            TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(TeamMenbersDO::getTid, getListRespVO.getId(), TeamMenbersDO::getType, 1);
            getListRespVO.setCaptainName(teamMenbersDO.getNickname());
            getListRespVO.setCaptainPhone(teamMenbersDO.getPhone());

            // 平台平均分
            List<PlatformScoreDO> platformScoreDOS = platformScoreMapper.selectList(new LambdaQueryWrapperX<PlatformScoreDO>()
                    .eq(PlatformScoreDO::getTeamId, teamsDO.getId()).eq(PlatformScoreDO::getScheduleId, schedulesDO.getId()));
            BigDecimal averageGrade = platformScoreDOS.stream()
                    .map(PlatformScoreDO::getGrade)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            averageGrade = (platformScoreDOS.size() > 0) ? averageGrade : BigDecimal.ZERO;
            getListRespVO.setPlatformScoreDOList(platformScoreDOS);

            // 作品平均分
            List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()).eq(WorksDO::getType, 0));

            List<WorksGradeDO> worksGradeDOS = worksGradeMapper.selectPdf(schedulesDO.getId(), teamsDO.getId());
            if (!worksGradeDOS.isEmpty()) {
                if (!worksGradeDOS.get(0).getUrl().isEmpty()) {
                    getListRespVO.setUrl(worksGradeDOS.get(0).getUrl());
                }
            }
            BigDecimal wg = worksDOS.stream()
                    .map(worksDO -> worksGradeDOS
                            .stream()
                            .map(WorksGradeDO::getGrade)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add))
                    .findFirst()
                    .orElse(BigDecimal.ZERO);
            if (worksGradeDOS.isEmpty()) {

                wg = BigDecimal.ZERO;
            } else {
                wg = wg.divide(BigDecimal.valueOf(worksGradeDOS.size()), 2, RoundingMode.HALF_UP);
            }
            getListRespVO.setWorksGradeDOList(worksGradeDOS);

            // 最终平均分
            BigDecimal average = (averageGrade.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP).add(wg.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP)));
            getListRespVO.setCount3(average);
            respVOList.add(getListRespVO);
        });
        // MyBatis Plus 查询
        PageParam pageParam = new PageParam();
        pageParam.setPageSize(pageSize);
        pageParam.setPageNo(pageIndex);
        IPage<getDetailRespVO> mpPage = MyBatisUtils.buildPage(pageParam);
        AtomicInteger i = new AtomicInteger(1);
        List<getDetailRespVO> collect = respVOList.stream().sorted(Comparator.comparing(getDetailRespVO::getCount3).reversed()).peek(getDetailRespVO -> getDetailRespVO.setIndex(i.getAndIncrement())).collect(Collectors.toList());
        List<getDetailRespVO> respVOList1 = paginateList(collect, pageSize, pageIndex);
        //进行按照总平均分排序，从高到底
        mpPage.setRecords(respVOList1);
        mpPage.setTotal(respVOList.size());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    @Override
    public PageResult<getDetailRespVO> getDetailListPageZ(Integer id, Integer pageSize, Integer pageIndex) {
        //总决赛详细分数展示
        //获取赛程信息
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        String[] teamIds = schedulesDO.getTeamIds().split(",");
        List<getDetailRespVO> respVOList = new ArrayList<>();
        List<TeamsDO> teamsDOS = teamsMapper.selectBatchIds(Arrays.asList(teamIds));
//        List<String> juryIdList = Arrays.asList(schedulesDO.getJuryIds().split(","));
//        List<String> juryNames = new ArrayList<>();
//        List<String> juryPhones = new ArrayList<>();
//        for (String juryId1 : juryIdList) {
//            Integer uid= juryMapper.selectById(juryId1).getUid();
//            AdminUserDO userDO = userMapper.selectById(uid);
//            juryNames.add(userDO.getNickname());
//            juryPhones.add(userDO.getMobile());
//        }
        teamsDOS.forEach(teamsDO -> {
            getDetailRespVO getListRespVO = BeanUtils.toBean(teamsDO, getDetailRespVO.class);
            //获取视频评语
            WorksDO work = worksMapper.selectOne(new LambdaQueryWrapperX<WorksDO>()
                    .eq(WorksDO::getScheduleId, schedulesDO.getId())
                    .eq(WorksDO::getTeamId, getListRespVO.getId())
                    .eq(WorksDO::getType, 1));

//            // 平台平均分
//            BigDecimal tgrade = BigDecimal.ZERO;
            PlatformScoreDO platformScoreDOS = platformScoreMapper.selectOne(new LambdaQueryWrapperX<PlatformScoreDO>()
                    .eq(PlatformScoreDO::getTeamId, teamsDO.getId()).eq(PlatformScoreDO::getScheduleId, schedulesDO.getId()));
//            if (platformScoreDOS != null) {
//                tgrade = platformScoreDOS.getGrade();
//            }
            // MP4 平均分
            List<WorksDO> worksDOS1 = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, schedulesDO.getId()).eq(WorksDO::getType, 1));
            BigDecimal MP4 = BigDecimal.ZERO;
            if (!worksDOS1.isEmpty()) {
                List<WorksGradeDO> worksGradeDOList = worksGradeMapper.selectT(schedulesDO.getId(), teamsDO.getId());
//                for (WorksGradeDO works:worksGradeDOList){
//                    Integer uid =juryMapper.selectById(works.getJuryId()).getUid();
//                    AdminUserDO userDO = userMapper.selectById(uid);
//                    works.setJuryName(userDO.getNickname());
//                    works.setJuryPhone(userDO.getMobile());
//                }
                getListRespVO.setWorksGradeDOList(worksGradeDOList);
                List<BigDecimal> grades = worksGradeDOList.stream()
                        .map(WorksGradeDO::getGrade)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());

                if (!grades.isEmpty()) {
                    BigDecimal sum = grades.stream()
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    MP4 = sum.divide(BigDecimal.valueOf(grades.size()), 2, RoundingMode.HALF_UP);
                } else {
                    MP4 = BigDecimal.ZERO;
                }

            }

            // 计算平均值
            BigDecimal averageGrade = MP4.multiply(new BigDecimal("0.5")).setScale(2, RoundingMode.HALF_UP);
            List<PlatformScoreDO> list = new ArrayList<>();
            if (platformScoreDOS != null) {
                PlatformScoreDO platformScoreDO = BeanUtils.toBean(platformScoreDOS, PlatformScoreDO.class);
                platformScoreDO.setGrade(averageGrade);
                list.add(platformScoreDO);
                //返回tiktok和评委mp4作品的平均分
                getListRespVO.setPlatformScoreDOList(list);
            }
            getListRespVO.setPlatformScoreDOList(list);
            // 作品平均分
            List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>()
                    .eq(WorksDO::getScheduleId, schedulesDO.getId())
                    .eq(WorksDO::getType, 0));
            BigDecimal wg = BigDecimal.ZERO;
            if (worksDOS.isEmpty()) {
                List<WorksGradeDO> worksGradeDOList = worksGradeMapper.selectT(schedulesDO.getId(), teamsDO.getId());
                getListRespVO.setWorksGradeDOList(worksGradeDOList);
            } else {
                List<WorksGradeDO> worksGradeDOList1 = worksGradeMapper.selectPdf(schedulesDO.getId(), teamsDO.getId());
                List<BigDecimal> grades1 = worksGradeDOList1.stream()
                        .map(WorksGradeDO::getGrade)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                // 计算平均值
                if (grades1.isEmpty()) {
                    wg = BigDecimal.ZERO;
                } else {
                    BigDecimal sum1 = grades1.stream()
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    wg = sum1.divide(BigDecimal.valueOf(grades1.size()), 2, RoundingMode.HALF_UP);
                }
                getListRespVO.setWorksGradeDOList(worksGradeDOList1);
            }
            //最终平均分
            if (averageGrade.equals(BigDecimal.ZERO) && wg.equals(BigDecimal.ZERO)) {
                getListRespVO.setCount3(BigDecimal.ZERO);
            } else {
                getListRespVO.setCount3(averageGrade.add(wg.multiply(new BigDecimal("1.0")).setScale(2, RoundingMode.HALF_UP)));
            }
            respVOList.add(getListRespVO);
        });
        // MyBatis Plus 查询
        PageParam pageParam = new PageParam();
        pageParam.setPageSize(pageSize);
        pageParam.setPageNo(pageIndex);
        IPage<getDetailRespVO> mpPage = MyBatisUtils.buildPage(pageParam);
        AtomicInteger i = new AtomicInteger(1);
        List<getDetailRespVO> collect = respVOList.stream().sorted(Comparator.comparing(getDetailRespVO::getCount3).reversed()).peek(getDetailRespVO -> getDetailRespVO.setIndex(i.getAndIncrement())).collect(Collectors.toList());
        List<getDetailRespVO> respVOList1 = paginateList(collect, pageSize, pageIndex);
        //进行按照总平均分排序，从高到底
        mpPage.setRecords(respVOList1);
        mpPage.setTotal(respVOList.size());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    public <T> List<T> paginateList(List<T> dataList, int pageSize, int pageIndex) {
        int totalItems = dataList.size();
        int startIdx = (pageIndex - 1) * pageSize;
        int endIdx = Math.min(startIdx + pageSize, totalItems);
        return dataList.subList(startIdx, endIdx);
    }

    //竞赛时间冲突划分
    public boolean checkTimeConflict(LocalDateTime newStartTime, LocalDateTime newEndTime) {
        List<SchedulesDO> competitions = schedulesMapper.selectList();
        for (SchedulesDO competition : competitions) {
            //竞赛开始时间 ，评委结束时间
            if ((newStartTime.isAfter(competition.getStartTime()) && newStartTime.isBefore(competition.getPendTime())) ||
                    (newEndTime.isAfter(competition.getStartTime()) && newEndTime.isBefore(competition.getPendTime())) ||
                    (newStartTime.isBefore(competition.getStartTime()) && newEndTime.isAfter(competition.getPendTime()))) {
                return true; // 时间冲突
            }
        }
        return false; // 时间不冲突
    }

    //评委评分时间冲突划分
    public boolean checkTimeConflict1(LocalDateTime newStartTime, LocalDateTime newEndTime, Integer jId) {
        List<SchedulesDO> competitions = schedulesMapper.selectList(new LambdaQueryWrapperX<SchedulesDO>().like(SchedulesDO::getJuryIds, jId));
        for (SchedulesDO competition : competitions) {
            //竞赛开始时间 ，评委结束时间
            if ((newStartTime.isAfter(competition.getPstartTime()) && newStartTime.isBefore(competition.getPendTime())) ||
                    (newEndTime.isAfter(competition.getPstartTime()) && newEndTime.isBefore(competition.getPendTime())) ||
                    (newStartTime.isBefore(competition.getPstartTime()) && newEndTime.isAfter(competition.getPendTime()))) {
                return true; // 时间冲突
            }
        }
        return false; // 时间不冲突
    }

    //同一队伍现在无法同一时间在别的竞赛
    public boolean checkTimeConflict2(LocalDateTime newStartTime, LocalDateTime newEndTime, Integer tid, Integer currentId) {
        // 查询存在时间重叠的竞赛记录
        LambdaQueryWrapper<SchedulesDO> queryWrapper = new LambdaQueryWrapper<SchedulesDO>()
                .like(SchedulesDO::getTeamIds, tid)
                .and(wrapper -> wrapper
                        .between(SchedulesDO::getPstartTime, newStartTime, newEndTime)
                        .or()
                        .between(SchedulesDO::getPendTime, newStartTime, newEndTime)
                        .or()
                        .ge(SchedulesDO::getPstartTime, newStartTime)
                        .le(SchedulesDO::getPendTime, newEndTime)
                );

        // 如果是修改操作且 currentId 不为空，排除当前记录
        if (currentId != null) {
            queryWrapper.ne(SchedulesDO::getId, currentId);
        }

        Long count = schedulesMapper.selectCount(queryWrapper);
        return count > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createSchedules(SchedulesSaveReqVO createReqVO) {
        // createReqVO.setPstartTime(createReqVO.getStartTime());
        // createReqVO.setPendTime(createReqVO.getEndTime());
        // createReqVO.setGroupCount(1);
        String teamIds = createReqVO.getTeamIds();
        String[] split = teamIds.split(",");
        Set<String> phones = new HashSet<>();
        Integer type = createReqVO.getType();
        if (type == 0) {
            //预选赛
            //查看当前省份中是否有这段时间的比赛，如果库里面没有当前省份，直接插入即可
            String province = createReqVO.getProvince();
            // //判断是否团队负责人重复,同一赛程不能有相同团队队长的信息
            int i = 0;
            for (String id : split) {
                //团队id
                int teamId = Integer.parseInt(id);
                //队长信息
                TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getType, 1).eq(TeamMenbersDO::getTid, teamId));
                if (teamMenbersDO == null) {
                    throw exception(GOODS_ADVERTISES_NOT_EXISTS);
                }
                String phone = teamMenbersDO.getPhone();
                phones.add(phone);
                i++;
                //判断同一时间是否已经出现这个队伍在别的团队
                if (checkTimeConflict2(createReqVO.getPstartTime(), createReqVO.getPendTime(), teamId, null)) {
                    throw exception(GOODS_COUPONS_NOT_EXISTS);
                }
            }
            String juryIds = createReqVO.getJuryIds();
            List<Integer> jIds = Arrays.stream(juryIds.split(",")).map(Integer::parseInt).collect(Collectors.toList());
            for (Integer jId : jIds) {
                Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>()
                        .between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                        .like(SchedulesDO::getJuryIds, jId));
                if (aLong != 0) {
                    // 判断时间冲突，预选赛是可以不同省份进行同一时间预选赛的
                    aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>()
                            .between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                            .eq(SchedulesDO::getType, 0)
                            .eq(SchedulesDO::getProvince, createReqVO.getProvince())
                            .last(" and id!=" + createReqVO.getId()));
                    if (aLong != 0) {
                        if (checkTimeConflict1(createReqVO.getPstartTime(), createReqVO.getPendTime(), jId)) {
                            //一个评委一次只能评审一个比赛
                            throw exception(COUPONS_NOT_EXISTS);
                        }
                    }
                    if (phones.size() != i) {
                        throw exception(SCHEDULES_NOT_CREATE1);
                    } else {
                        // 插入
                        SchedulesDO schedules = BeanUtils.toBean(createReqVO, SchedulesDO.class);
                        //库中评教最晚结束时间
                        SchedulesDO pend = schedulesMapper.selectOne(new LambdaQueryWrapperX<SchedulesDO>().orderByDesc(SchedulesDO::getPendTime).eq(SchedulesDO::getType, type).eq(SchedulesDO::getProvince, province).last(" limit 1"));
                        if (pend == null) {
                            //当前不存在预选赛赛程
                            schedulesMapper.insert(schedules);
                        } else {
                            aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                                    .eq(SchedulesDO::getType, 0).eq(SchedulesDO::getProvince, createReqVO.getProvince()));

                            boolean b = checkTimeConflict(createReqVO.getStartTime(), createReqVO.getPendTime());
                            if (b) {
                                aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                                        .eq(SchedulesDO::getType, 0).eq(SchedulesDO::getProvince, createReqVO.getProvince()).ne(createReqVO.getId() != null, SchedulesDO::getId, createReqVO.getId()));
                                if (aLong != 0) {
                                    // pendTime 在 startTime 之前
                                    throw exception(SCHEDULES_NOT_CREATE);
                                } else {
                                    // pendTime 在 startTime 之后
                                    schedulesMapper.insert(schedules);
                                }
                            }
                            //进行分组数量入库
                            List<GroupDO> schedulesGroup = getSchedulesGroup(schedules.getId(), createReqVO.getGroupCount());
                            //先删除
                            groupMapper.delete(new LambdaQueryWrapperX<GroupDO>().eq(GroupDO::getSId, createReqVO.getId()));
                            groupMapper.insertBatch(schedulesGroup);
                            return schedules.getId();
                        }
                    }
                }
            }
        } else {
            // 全国总决赛
            int i = 0;
            for (String id : split) {
                int teamId = Integer.parseInt(id);
                //队长信息
                TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getType, 1).eq(TeamMenbersDO::getTid, teamId));
                String phone = teamMenbersDO.getPhone();
                phones.add(phone);
                i++;
                //判断同一时间是否已经出现这个队伍在别的团队
                if (checkTimeConflict2(createReqVO.getPstartTime(), createReqVO.getPendTime(), teamId, null)) {
                    throw exception(GOODS_COUPONS_NOT_EXISTS);
                }
            }
            if (phones.size() != i) {
                throw exception(SCHEDULES_NOT_CREATE1);
            } else {
                String juryIds = createReqVO.getJuryIds();
                List<Integer> jIds = Arrays.stream(juryIds.split(",")).map(Integer::parseInt).collect(Collectors.toList());
                for (Integer jId : jIds) {
                    Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                            .like(SchedulesDO::getJuryIds, jId));
                    if (aLong != 0) {
                        // 一个评委一次只能评审一个比赛，不同的省比赛
                        throw exception(COUPONS_NOT_EXISTS);
                    }
                    if (checkTimeConflict1(createReqVO.getPstartTime(), createReqVO.getPendTime(), jId)) {
                        //一个评委一次只能评审一个比赛
                        throw exception(COUPONS_NOT_EXISTS);
                    }
                }
                // 插入
                SchedulesDO schedules = BeanUtils.toBean(createReqVO, SchedulesDO.class);
                //库中评教最晚结束时间
                SchedulesDO pend = schedulesMapper.selectOne(new LambdaQueryWrapperX<SchedulesDO>().orderByDesc(SchedulesDO::getPendTime).eq(SchedulesDO::getType, type).last(" limit 1"));
                if (pend == null) {
                    //当前不存在总决赛赛程
                    schedulesMapper.insert(schedules);
                } else {
                    Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, createReqVO.getStartTime(), createReqVO.getPendTime())
                            .eq(SchedulesDO::getType, 0).eq(SchedulesDO::getProvince, createReqVO.getProvince()));
                    boolean b = checkTimeConflict(createReqVO.getStartTime(), createReqVO.getPendTime());
                    if (b) {
                        // pendTime 在 startTime 之前
                        throw exception(SCHEDULES_NOT_CREATE);
                    } else {
                        // pendTime 在 startTime 之后
                        schedulesMapper.insert(schedules);
                    }
                }
                //分组数据
                //进行分组数量入库
                List<GroupDO> schedulesGroup = getSchedulesGroup(schedules.getId(), createReqVO.getGroupCount());
                //先删除
                groupMapper.delete(new LambdaQueryWrapperX<GroupDO>().eq(GroupDO::getSId, createReqVO.getId()));
                groupMapper.insertBatch(schedulesGroup);
                // 返回
                return schedules.getId();
            }
        }
        return null;
    }

    @Override
    public List<GroupDO> getSchedulesGroup(Integer sId, Integer count) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(sId);
        List<Integer> judges = Arrays.stream(schedulesDO.getJuryIds().split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        List<Integer> teams = Arrays.stream(schedulesDO.getTeamIds().split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        Map<Integer, Map<String, List<Integer>>> groupMap = new HashMap<>();
        int numGroups = count; // 根据评委数量计算组数
        int judgesPerGroup = (int) Math.ceil((double) judges.size() / numGroups);
        int teamsPerGroup = (int) Math.ceil((double) teams.size() / numGroups);
        Random random = new Random();
        for (int i = 1; i <= numGroups; i++) {
            Map<String, List<Integer>> groupInfo = new HashMap<>();
            List<Integer> judgeGroup = new ArrayList<>();
            List<Integer> teamGroup = new ArrayList<>();
            // 分配评委
            for (int j = 0; j < judgesPerGroup && !judges.isEmpty(); j++) {
                int randomIndex = random.nextInt(judges.size());
                judgeGroup.add(judges.remove(randomIndex));
            }
            // 分配团队
            for (int j = 0; j < teamsPerGroup && !teams.isEmpty(); j++) {
                int randomIndex = random.nextInt(teams.size());
                teamGroup.add(teams.remove(randomIndex));
            }
            groupInfo.put("judges", judgeGroup);
            groupInfo.put("teams", teamGroup);
            groupMap.put(i, groupInfo);
        }
        // 补足评委数量
        for (Map.Entry<Integer, Map<String, List<Integer>>> entry : groupMap.entrySet()) {
            int currentJudges = entry.getValue().get("judges").size();
            if (currentJudges < 3) {
                List<Integer> remainingJudges = new ArrayList<>(judges);
                remainingJudges.removeAll(entry.getValue().get("judges"));

                for (int i = 0; i < 3 - currentJudges && !remainingJudges.isEmpty(); i++) {
                    int randomIndex = random.nextInt(remainingJudges.size());
                    groupMap.get(entry.getKey()).get("judges").add(remainingJudges.remove(randomIndex));
                }
            }
        }
        // 平均分配剩余的团队
        for (int team : teams) {
            int groupIndex = random.nextInt(numGroups) + 1;
            groupMap.get(groupIndex).get("teams").add(team);
        }
        List<GroupDO> groupDOList = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, List<Integer>>> entry : groupMap.entrySet()) {
            GroupDO groupDO = new GroupDO();
            groupDO.setJIds(entry.getValue().get("judges").stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",")));
            groupDO.setTIds(entry.getValue().get("teams").stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",")));
            groupDO.setSId(sId);
            groupDOList.add(groupDO);
        }
        for (GroupDO groupDO : groupDOList) {
            if (groupDO.getJIds().isEmpty() || groupDO.getTIds().isEmpty()) {
                throw exception(GROUP_NOT_EXISTS111);
            }
        }

        return groupDOList;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSchedules(SchedulesSaveReqVO updateReqVO) {

        // 校验存在
        validateSchedulesExists(updateReqVO.getId());
        //判断是否在竞赛时间中，如果是不让修改数据
        SchedulesDO schedulesDO = schedulesMapper.selectById(updateReqVO.getId());
        LocalDateTime currentTime = LocalDateTime.now();
        LocalDateTime startTime = schedulesDO.getStartTime();
        LocalDateTime endTime = schedulesDO.getPendTime();
        if (currentTime.isAfter(startTime) && currentTime.isBefore(endTime)) {
            throw exception(COUNTRY_NOT_EXISTS);
        }
//        if ()
        Integer type = updateReqVO.getType();
        //判断是否团队负责人重复,同一赛程不能有相同团队队长的信息
        String teamIds = updateReqVO.getTeamIds();
        String[] split = teamIds.split(",");
        Set<String> phones = new HashSet<>();
        int i = 0;
        for (String id : split) {
            int teamId = Integer.parseInt(id);
            //队长信息
            TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getType, 1).eq(TeamMenbersDO::getTid, teamId));
            String phone = teamMenbersDO.getPhone();
            phones.add(phone);
            i++;
            //判断同一时间是否已经出现这个队伍在别的团队
            if (checkTimeConflict2(updateReqVO.getPstartTime(), updateReqVO.getPendTime(), teamId, updateReqVO.getId())) {
                throw exception(GOODS_COUPONS_NOT_EXISTS);
            }
        }
        if (phones.size() != i) {
            throw exception(SCHEDULES_NOT_CREATE1);
        } else {
            if (updateReqVO.getType() == 0) {
                //判断当前赛程的相同省份是否有比赛
                List<SchedulesDO> schedulesDOs = schedulesMapper.selectList(new LambdaQueryWrapperX<SchedulesDO>().eq(SchedulesDO::getType, type).eq(SchedulesDO::getProvince, updateReqVO.getProvince()).last(" and id!=" + updateReqVO.getId()));
                //如果只有自己这个赛程，那么直接修改即可
                if (schedulesDOs.size() == 0) {
                    fun(updateReqVO);
                } else if (schedulesDOs.size() == 1) {
                    //,还有一个情况，想改的这个省份现在也只有一个
                    throw exception(SCHEDULES_NOT_CREATE);
                } else {
                    //要不所有时间小于，要不就全部大于
                    //判断时间冲突，预选赛是可以不同省份进行同一时间预选赛的
                    Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, updateReqVO.getStartTime(), updateReqVO.getPendTime())
                            .eq(SchedulesDO::getType, 0).eq(SchedulesDO::getProvince, updateReqVO.getProvince()).last(" and id!=" + updateReqVO.getId()));
                    if (aLong != 0) {
//                    boolean b = checkTimeConflict(updateReqVO.getStartTime(), updateReqVO.getPendTime());
//                    if (b) {
                        //冲突
                        throw exception(SCHEDULES_NOT_CREATE);
                    } else {
                        fun(updateReqVO);

                    }
                }
            } else {
                //总决赛
                //要不所有时间小于，要不就全部大于
                Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, updateReqVO.getStartTime(), updateReqVO.getPendTime())
                        .eq(SchedulesDO::getType, 1).last(" and id!=" + updateReqVO.getId()));
//                if (aLong!=0){
                //如果只有的当前自己，就直接修改
                boolean b = checkTimeConflict(updateReqVO.getStartTime(), updateReqVO.getPendTime());
                if (b && aLong != 0) {
                    //冲突
                    throw exception(SCHEDULES_NOT_CREATE);
                } else {
                    fun(updateReqVO);
                }
            }

        }

    }

    @Transactional(rollbackFor = Exception.class)
    public void fun(SchedulesSaveReqVO updateReqVO) {
        // 插入
        SchedulesDO schedules = BeanUtils.toBean(updateReqVO, SchedulesDO.class);
        // pendTime 在 startTime 之后
        //团队ids修改，如果已有关联作品分数就不能删除，提示报错
        String teamIds1 = updateReqVO.getTeamIds();
        String[] split2 = teamIds1.split(",");
        List<Integer> newTids = Arrays.stream(split2).map(Integer::parseInt).collect(Collectors.toList());
        //原有tIds
        List<Integer> tIds = worksGradeMapper.getD(updateReqVO.getId());
        int count = 0;
        for (Integer num : tIds) {
            for (Integer num2 : newTids) {
                if (num.equals(num2)) {
                    count++;
                }
            }
        }
        if (count != tIds.size()) {
            throw exception(SCHEDULES_NOT_CREATE2);
        }
        schedulesMapper.updateById(schedules);
        //更改评委的时候，如果增加了评委就必须关联作品去（如果有团队已经上传了作品）
//        String juryIds = updateReqVO.getJuryIds();
//        String[] split1 = juryIds.split(",");
//        List<WorksGradeDO> addW=null;
//        //获得关联作品评分
//        for (String jId:split1){
////            Long aLong = schedulesMapper.selectCount(new LambdaQueryWrapperX<SchedulesDO>().between(SchedulesDO::getPendTime, updateReqVO.getStartTime(), updateReqVO.getPendTime())
////                    .like(SchedulesDO::getJuryIds, jId));
////            if(aLong!=0 && aLong!=1){
////                //一个评委一次只能评审一个比赛
////                throw exception(COUPONS_NOT_EXISTS);
////            }
//            if (checkTimeConflict1(updateReqVO.getPstartTime(), updateReqVO.getPendTime(), Integer.valueOf(jId))){
//                //一个评委一次只能评审一个比赛
//                throw exception(COUPONS_NOT_EXISTS);
//            }
//
//            //已有关联作品
//            boolean exists = isExists(Integer.valueOf(jId),updateReqVO.getId());
//            if (!exists){
//                //存在关联信息，使用进行创建关联其他团队
//                addW= worksGradeMapper.getZ(Integer.valueOf(jId), updateReqVO.getId());
//                break;
//            }
//        }
//        for (String jId:split1){
//            //已有关联作品
//            boolean exists = isExists1(Integer.valueOf(jId),updateReqVO.getId());
//            if (exists) {
//                //进行添加
//                if (addW==null){
//                    break;
//                }
//                for (WorksGradeDO worksGradeDO : addW) {
//                    worksGradeDO.setJuryId(Integer.valueOf(jId));
//                    worksGradeDO.setId(null);
//                    worksGradeDO.setGrade(null);
//                    worksGradeMapper.insert(worksGradeDO);
//                }
//            }
//        }

//        //进行分组数量入库
//        List<GroupDO> schedulesGroup = getSchedulesGroup(updateReqVO.getId(), updateReqVO.getGroupCount());
//        //先删除
//        groupMapper.delete(new LambdaQueryWrapperX<GroupDO>().eq(GroupDO::getSId, updateReqVO.getId()));
//        groupMapper.insertBatch(schedulesGroup);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSchedules(Integer id) {
        // 校验存在
        validateSchedulesExists(id);
        List<WorksDO> worksDOS = worksMapper.selectList(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, id));
        worksDOS.forEach(worksDO -> {
            Integer wId = worksDO.getId();
            worksGradeMapper.delete(new LambdaQueryWrapperX<WorksGradeDO>().eq(WorksGradeDO::getWorkId, wId));
        });
        worksMapper.delete(new LambdaQueryWrapperX<WorksDO>().eq(WorksDO::getScheduleId, id));
        // 删除
        schedulesMapper.deleteById(id);
    }

    private void validateSchedulesExists(Integer id) {
        if (schedulesMapper.selectById(id) == null) {
            throw exception(SCHEDULES_NOT_EXISTS);
        }
    }

    @Override
    public SchedulesRespVO getSchedules(Integer id) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        SchedulesRespVO schedulesRespVO = BeanUtils.toBean(schedulesDO, SchedulesRespVO.class);
//        String juryIds = schedulesRespVO.getJuryIds();
//        String[] split = juryIds.split(",");
//        List<JuryDO> juryDOS = juryMapper.selectBatchIds(Arrays.asList(split));
//        List<String> names = juryDOS.stream()
//                .map(juryDO -> {
//                    Integer uid = juryDO.getUid();
//                    return userMapper.selectById(uid).getNickname();
//                }).collect(Collectors.toList());
//        String res = String.join(",", names);
//        schedulesRespVO.setJuryNames(res);
        return schedulesRespVO;
    }

    @Override
    public PageResult<SchedulesDO> getSchedulesPage(SchedulesPageReqVO pageReqVO) {
        return schedulesMapper.selectPage(pageReqVO);
    }

    @Override
    public List<Integer> getTeams(Integer id) {
        SchedulesDO schedulesDO = schedulesMapper.selectOne(new LambdaQueryWrapperX<SchedulesDO>().eq(SchedulesDO::getId, id));

        String teamIdsStr = schedulesDO.getTeamIds();


        List<Integer> teams = Arrays.stream(teamIdsStr.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        System.out.println(teams); // 应输出 [123, 254, 24, 45]

        return teams;
    }

    public void writeDataToExcel(List<getDetailRespVO> getDetailRespVOList, HttpServletResponse response) throws
            IOException {

        Workbook workbook = new XSSFWorkbook();
        // 写入团队信息
        Sheet teamSheet = workbook.createSheet("团队详细分数");
        int rowNum = 0;
        //第一行
        Row teamHeaderRow = teamSheet.createRow(rowNum++);
        teamHeaderRow.createCell(0).setCellValue("排名");
        teamHeaderRow.createCell(1).setCellValue("团队名称");
        teamHeaderRow.createCell(9).setCellValue("学校名称");
        teamHeaderRow.createCell(10).setCellValue("作品名");
        teamHeaderRow.createCell(11).setCellValue("组别");
        teamHeaderRow.createCell(12).setCellValue("队长名");
        teamHeaderRow.createCell(13).setCellValue("队长手机号");
        teamHeaderRow.createCell(14).setCellValue("作品链接");
        // 合并单元格并设置值
        CellRangeAddress mergedRegion = new CellRangeAddress(0, 0, 2, 4); // 合并第一行的第2到第4列
        teamSheet.addMergedRegion(mergedRegion);
        Cell platformScoreCell = teamHeaderRow.createCell(2);
        platformScoreCell.setCellValue("平台操作得分");
        //第二行
        Row teamHeaderRow2 = teamSheet.createRow(rowNum++);
        teamHeaderRow2.createCell(2).setCellValue("亚马逊");
        teamHeaderRow2.createCell(3).setCellValue("速卖通");
        teamHeaderRow2.createCell(4).setCellValue("Shopee");
        AtomicInteger ii = new AtomicInteger(5);
        //处理第二行的评委评分
        getDetailRespVO maxWorksGradeVO = null;
        int maxWorksGradeCount = 0;
        for (getDetailRespVO vo : getDetailRespVOList) {
            int worksGradeCount = vo.getWorksGradeDOList().size();
            if (worksGradeCount > maxWorksGradeCount) {
                maxWorksGradeCount = worksGradeCount;
                maxWorksGradeVO = vo;
            }
        }
        List<WorksGradeDO> worksGradeDOList = maxWorksGradeVO.getWorksGradeDOList();
        AtomicReference<Integer> int1 = new AtomicReference<>();
        AtomicInteger atomicInteger1 = new AtomicInteger(1);
        worksGradeDOList.forEach(worksGradeDO -> {
            //依次添加到5列开始
            int1.set(ii.intValue());
            teamHeaderRow2.createCell(ii.getAndIncrement()).setCellValue("评委" + atomicInteger1.getAndIncrement() + "号");
        });
        int i1 = int1.get();
        // 合并单元格并设置值
        if (i1 == 5) {
            teamHeaderRow.createCell(5).setCellValue("选品方案得分(评委给分)");
        } else {
            CellRangeAddress mergedRegion1 = new CellRangeAddress(0, 0, 5, i1); // 合并第一行的第5到第...列
            teamSheet.addMergedRegion(mergedRegion1);
            teamHeaderRow.createCell(5).setCellValue("选品方案得分(评委给分)");
        }
        teamHeaderRow.createCell(ii.intValue()).setCellValue("总分");
        //开始填数据
        for (getDetailRespVO gg : getDetailRespVOList) {
            Row row = teamSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(gg.getIndex());
            row.createCell(1).setCellValue(gg.getName());
            row.createCell(9).setCellValue(gg.getSchool());
            row.createCell(11).setCellValue(gg.getDegree());
            row.createCell(14).setCellValue(gg.getUrl());
            //平台操作得分

            List<PlatformScoreDO> platformScoreDOList = gg.getPlatformScoreDOList();
            for (int j = 0; j < 3; j++) {
                if (j < platformScoreDOList.size()) {
                    PlatformScoreDO platformScoreDO = platformScoreDOList.get(j);
                    if (platformScoreDO != null) {
                        BigDecimal grade = platformScoreDO.getGrade();
                        String gradeString = (grade == null || grade.equals(BigDecimal.ZERO)) ? "无成绩" : grade.toString();

                        int cellIndex = 2 + platformScoreDO.getType();
                        row.createCell(cellIndex).setCellValue(gradeString);
                    }
                } else {
                    row.createCell(j + 2).setCellValue("无成绩");
                }
            }
//            for (int j = 0; j < 3; j++) {
//                if (j < platformScoreDOList.size()) {
//                    PlatformScoreDO platformScoreDO = platformScoreDOList.get(j);
//                    if (platformScoreDO==null) continue;
//                    //亚马逊
//                    if (platformScoreDO.getType()==0){
//                        if (platformScoreDO.getGrade() == null || platformScoreDO.getGrade().equals(BigDecimal.ZERO)) {
//                        row.createCell(i.getAndIncrement()).setCellValue("无成绩");
//                    } else {
//                        BigDecimal grade = platformScoreDO.getGrade();
//                        row.createCell(i.getAndIncrement()).setCellValue(grade.toString());
//                    }
//                    }
//                    //速卖通
//                    else if (platformScoreDO.getType()==1){
//                    if (platformScoreDO.getGrade() == null || platformScoreDO.getGrade().equals(BigDecimal.ZERO)) {
//                        row.createCell(i.getAndIncrement()).setCellValue("无成绩");
//                    } else {
//                        BigDecimal grade = platformScoreDO.getGrade();
//                        row.createCell(i.getAndIncrement()).setCellValue(grade.toString());
//                    }
//                    }else {
//                    if (platformScoreDO.getGrade() == null || platformScoreDO.getGrade().equals(BigDecimal.ZERO)) {
//                        row.createCell(i.getAndIncrement()).setCellValue("无成绩");
//                    } else {
//                        BigDecimal grade = platformScoreDO.getGrade();
//                        row.createCell(i.getAndIncrement()).setCellValue(grade.toString());
//                    }
//                    }
//                } else {
//                    row.createCell(i.getAndIncrement()).setCellValue("无成绩");
//                }
//            }
            AtomicInteger i = new AtomicInteger(5);
            //评委作品评分
//            int cc=i1-5;
            List<WorksGradeDO> worksGradeDOList1 = gg.getWorksGradeDOList();


            if (worksGradeDOList1.size() > 0) {
                row.createCell(10).setCellValue(worksGradeDOList1.get(0).getName());

                for (int j = 0; j < worksGradeDOList.size(); j++) {
                    if (j < worksGradeDOList1.size()) {
                        WorksGradeDO worksGradeDO = worksGradeDOList1.get(j);
                        if (worksGradeDO == null || worksGradeDO.getGrade() == null || worksGradeDO.getGrade().equals(BigDecimal.ZERO)) {
                            row.createCell(i.getAndIncrement()).setCellValue("无成绩");
                        } else {
                            String s = worksGradeDO.getGrade().toString();
                            row.createCell(i.getAndIncrement()).setCellValue(s);

                        }
                    } else {
                        row.createCell(i.getAndIncrement()).setCellValue("无成绩");
                    }
                }
            }
            //选品评委得分
            row.createCell(ii.intValue()).setCellValue(String.valueOf(gg.getCount3()));
            TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(TeamMenbersDO::getTid, gg.getId(), TeamMenbersDO::getType, 1);
            row.createCell(12).setCellValue(teamMenbersDO.getNickname());
            row.createCell(13).setCellValue(teamMenbersDO.getPhone());
        }

        String filename = "赛程详细分数表.xlsx"; // Excel文件名
        try {
            response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, StandardCharsets.UTF_8.name()));
            response.setContentType("application/vnd.ms-excel;charset=UTF-8");
            try (ServletOutputStream outputStream = response.getOutputStream()) {
                workbook.write(outputStream);
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    workbook.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void writeDataToExcel1(List<getDetailRespVO> getDetailRespVOList, HttpServletResponse
            response) {
//        Workbook workbook = new XSSFWorkbook();
//        Sheet teamSheet = workbook.createSheet("团队详细分数");
//        int rowNum = 0;
//
//        // 第一行 - 标题
//        Row teamHeaderRow = teamSheet.createRow(rowNum++);
//        teamHeaderRow.createCell(0).setCellValue("排名");
//        teamHeaderRow.createCell(1).setCellValue("团队名称");
//
//        // 设置平台操作得分标题
//        Cell platformScoreCell = teamHeaderRow.createCell(2);
//        platformScoreCell.setCellValue("平台操作得分");
//
//        // 第二行 - 子标题
//        Row teamHeaderRow2 = teamSheet.createRow(rowNum++);
//        teamHeaderRow2.createCell(2).setCellValue("TikTok直播电商");
//
//        AtomicInteger currentColumnIndex = new AtomicInteger(3);
//        AtomicInteger juryIndex = new AtomicInteger(1);
//
//        // 找到最大评委评分数量的对象
//        getDetailRespVO maxWorksGradeVO = getDetailRespVOList.stream()
//                .max(Comparator.comparingInt(vo -> vo.getWorksGradeDOList().size()))
//                .orElse(null);
//
//        if (maxWorksGradeVO != null) {
//            maxWorksGradeVO.getWorksGradeDOList().forEach(worksGradeDO -> {
//                teamHeaderRow2.createCell(currentColumnIndex.getAndIncrement()).setCellValue("评委" + juryIndex.getAndIncrement() + "号");
//            });
//        }
//
//        // 合并单元格并设置“选品方案得分(评委给分)”标题
//        int lastMergedColumnIndex = currentColumnIndex.get() - 1;
//        if (lastMergedColumnIndex > 3) {
//            teamSheet.addMergedRegion(new CellRangeAddress(0, 0, 3, lastMergedColumnIndex));
//        }
//        teamHeaderRow.createCell(3).setCellValue("选品方案得分(评委给分)");
//
//        // 添加总分标题
//        teamHeaderRow.createCell(currentColumnIndex.getAndIncrement()).setCellValue("总分");
//
//        // 添加评语标题
//        teamHeaderRow.createCell(currentColumnIndex.getAndIncrement()).setCellValue("直播视频方案评语");
//
//        // 填写数据
//        for (getDetailRespVO vo : getDetailRespVOList) {
//            Row row = teamSheet.createRow(rowNum++);
//            row.createCell(0).setCellValue(vo.getIndex());
//            row.createCell(1).setCellValue(vo.getName());
//
//            // 填写平台操作得分
//            List<PlatformScoreDO> platformScoreDOList = vo.getPlatformScoreDOList();
//            if (!platformScoreDOList.isEmpty()) {
//                PlatformScoreDO platformScoreDO = platformScoreDOList.get(0);
//                row.createCell(2).setCellValue(platformScoreDO != null && platformScoreDO.getGrade() != null
//                        ? platformScoreDO.getGrade().toString() : "无成绩");
//            } else {
//                row.createCell(2).setCellValue("无成绩");
//            }
//
//            // 填写评委评分
//            AtomicInteger cellIndex = new AtomicInteger(3);
//            List<WorksGradeDO> worksGradeDOList = vo.getWorksGradeDOList();
//            for (int j = 0; j < maxWorksGradeVO.getWorksGradeDOList().size(); j++) {
//                if (j < worksGradeDOList.size()) {
//                    WorksGradeDO worksGradeDO = worksGradeDOList.get(j);
//                    row.createCell(cellIndex.getAndIncrement()).setCellValue(worksGradeDO != null && worksGradeDO.getGrade() != null
//                            ? worksGradeDO.getGrade().toString() : "无成绩");
//                } else {
//                    row.createCell(cellIndex.getAndIncrement()).setCellValue("无成绩");
//                }
//            }
//
//            // 填写总分
//            row.createCell(cellIndex.getAndIncrement()).setCellValue(String.valueOf(vo.getCount3()));
//
//            // 填写评语
////            List comment = vo.getComments(); // 使用getComments()方法获取评语
////            row.createCell(cellIndex.getAndIncrement()).setCellValue(comment != null ? comment : "无评语");
//        }
//
//        // 准备下载 Excel 文件的响应
//        String filename = "赛程详细分数表.xlsx";
//        try {
//            response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, StandardCharsets.UTF_8.name()));
//            response.setContentType("application/vnd.ms-excel;charset=UTF-8");
//            try (ServletOutputStream outputStream = response.getOutputStream()) {
//                workbook.write(outputStream);
//            } finally {
//                workbook.close();
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
        Workbook workbook = new XSSFWorkbook();
        Sheet teamSheet = workbook.createSheet("团队评分详情");
        int rowNum = 0;

// 第一行 - 标题
        Row teamHeaderRow = teamSheet.createRow(rowNum++);
        teamHeaderRow.createCell(0).setCellValue("编号");
        teamHeaderRow.createCell(1).setCellValue("团队名称");
        teamHeaderRow.createCell(2).setCellValue("学校");

// 找到最多 `WorksGradeDO` 的团队，确定评委列数
        getDetailRespVO maxWorksGradeVO = getDetailRespVOList.stream()
                .max(Comparator.comparingInt(vo -> vo.getWorksGradeDOList().size()))
                .orElse(null);

// 动态生成评委评分列标题
        if (maxWorksGradeVO != null) {
            for (int i = 0; i < maxWorksGradeVO.getWorksGradeDOList().size(); i++) {
                teamHeaderRow.createCell(3 + i).setCellValue("评委" + (i + 1) + "评分");
            }
        }

// 遍历每个 `getDetailRespVO` 并输出信息
        for (getDetailRespVO vo : getDetailRespVOList) {
            Row row = teamSheet.createRow(rowNum++);

            // 填写团队编号和名称
            String[] teamInfo = vo.getName().split(" - ");
            row.createCell(0).setCellValue(teamInfo[0]); // 编号
            row.createCell(1).setCellValue(teamInfo.length > 1 ? teamInfo[1] : "未知"); // 团队名称
            row.createCell(2).setCellValue(vo.getSchool() != null ? vo.getSchool() : "未知"); // 学校

            // 填写每个评委的评分
            List<WorksGradeDO> worksGradeDOList = vo.getWorksGradeDOList();
            for (int j = 0; j < maxWorksGradeVO.getWorksGradeDOList().size(); j++) {
                if (j < worksGradeDOList.size()) {
                    WorksGradeDO worksGradeDO = worksGradeDOList.get(j);
                    row.createCell(3 + j).setCellValue(worksGradeDO.getGrade() != null ? worksGradeDO.getGrade().toString() : "无成绩");
                } else {
                    row.createCell(3 + j).setCellValue("无成绩"); // 填充空位
                }
            }
        }

// 准备下载 Excel 文件的响应
        String filename = "团队评分详情.xlsx";
        try {
            response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, StandardCharsets.UTF_8.name()));
            response.setContentType("application/vnd.ms-excel;charset=UTF-8");
            try (ServletOutputStream outputStream = response.getOutputStream()) {
                workbook.write(outputStream);
            } finally {
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}