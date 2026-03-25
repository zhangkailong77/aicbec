package com.srwasu.module.race.service.jury;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.race.controller.admin.jury.vo.JuryInfoRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryPageReqVO;
import com.srwasu.module.race.controller.admin.jury.vo.JuryRespVO;
import com.srwasu.module.race.controller.admin.jury.vo.JurySaveReqVO;
import com.srwasu.module.race.controller.admin.schedules.vo.getGradingProgressListVO;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import com.srwasu.module.race.dal.mysql.jury.JuryMapper;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import com.srwasu.module.race.dal.mysql.worksgrade.WorksGradeMapper;
import com.srwasu.module.race.service.schedules.SchedulesService;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.dataobject.user.AdminUserDO;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import com.srwasu.module.system.dal.mysql.user.AdminUserMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.JURY_NOT_EXISTS;
import static com.srwasu.module.race.enums.ErrorCodeConstants.JURY_IS_EXISTS;

/**
 * 用户-评委关联信息表	 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class JuryServiceImpl implements JuryService {

    @Resource
    private JuryMapper juryMapper;
    @Resource
    private AdminUserMapper userMapper;
    @Resource
    private UserRoleMapper userRoleMapper;
    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private SchedulesMapper schedulesMapper;

    @Resource
    private SchedulesService schedulesService;

    @Resource
    private WorksGradeMapper worksGradeMapper;



    @Override
    public JuryRespVO createJury(JurySaveReqVO createReqVO) {
        // 插入
        JuryDO jury = BeanUtils.toBean(createReqVO, JuryDO.class);
        if (userMapper.selectByUsername(createReqVO.getPhone())!=null){
            throw exception(JURY_IS_EXISTS);
        }else {
            //先插入用户
            AdminUserDO adminUserDO=new AdminUserDO();
            String newPwd = passwordEncoder.encode(createReqVO.getPassword());
            adminUserDO.setPassword(newPwd); //密码
            adminUserDO.setUsername(createReqVO.getPhone());//用户名
            adminUserDO.setNickname(createReqVO.getNickname());//昵称
            adminUserDO.setMobile(createReqVO.getPhone());//手机号
            adminUserDO.setDeptId(100L);
            userMapper.insert(adminUserDO);
            Long uid = adminUserDO.getId();
            //插入角色关联表
            UserRoleDO userRoleDO = new UserRoleDO();
            userRoleDO.setUserId(uid);
            userRoleDO.setRoleId(142L);//评委角色id
            userRoleMapper.insert(userRoleDO);
            //插入评委
            jury.setUid(Math.toIntExact(uid));
            juryMapper.insert(jury);
            // 返回
            return getJury(jury.getId());
        }

    }

    @Override
    public void updateJury(JurySaveReqVO updateReqVO) {
        // 校验存在
        validateJuryExists(updateReqVO.getId());
        // 更新
        JuryDO updateObj = BeanUtils.toBean(updateReqVO, JuryDO.class);
        //评委表修改
        juryMapper.updateById(updateObj);
        //user修改
        AdminUserDO adminUserDO = new AdminUserDO();
        adminUserDO.setId(Long.valueOf(updateObj.getUid()));
        adminUserDO.setNickname(updateReqVO.getNickname());
        adminUserDO.setUsername(updateReqVO.getPhone());//电话作为名字
        adminUserDO.setMobile(updateReqVO.getPhone());//手机号
        adminUserDO.setDeptId(100L);
        if (updateReqVO.getPassword()!=null){
            String newPwd = passwordEncoder.encode(updateReqVO.getPassword());
            adminUserDO.setPassword(newPwd);
        }
        userMapper.updateById(adminUserDO);
    }

    @Override
    public void deleteJury(Integer id) {
        // 校验存在
        validateJuryExists(id);
        // 删除
        JuryDO juryDO = juryMapper.selectById(id);
        //用户删除
        userMapper.deleteById(juryDO.getUid());
        //用户权限关联表删除
        userRoleMapper.delete(new QueryWrapperX<UserRoleDO>().eq("user_id",juryDO.getUid()));
        juryMapper.deleteById(id);
    }

    private void validateJuryExists(Integer id) {
        if (juryMapper.selectById(id) == null) {
            throw exception(JURY_NOT_EXISTS);
        }
    }

    @Override
    public JuryRespVO getJury(Integer id) {
        JuryDO juryDO = juryMapper.selectById(id);
        JuryRespVO juryRespVO = BeanUtils.toBean(juryDO, JuryRespVO.class);
        AdminUserDO adminUserDO = userMapper.selectById(juryDO.getUid());
        juryRespVO.setNickname(adminUserDO.getNickname());
        System.err.println(adminUserDO);
        return juryRespVO;
    }

    @Override
    public PageResult<JuryRespVO> getJuryPage(JuryPageReqVO pageReqVO) {
        //获取评委分页
        List<Long> uidList=new ArrayList<>();
        if (!ObjectUtils.isEmpty(pageReqVO.getNickname())){
            List<AdminUserDO> username = userMapper.selectList(new QueryWrapper<AdminUserDO>().like("nickname", pageReqVO.getNickname()));
            if (!ObjectUtils.isEmpty(username)){
                uidList.addAll(username.stream().map(AdminUserDO::getId).collect(Collectors.toList()));
            }
        }
        PageResult<JuryDO> juryDOPageResult =new PageResult<>();
        if (!ObjectUtils.isEmpty(uidList)){
            pageReqVO.setIudList(uidList);
            juryDOPageResult=juryMapper.selectPage(pageReqVO, new LambdaQueryWrapperX<JuryDO>()
                    .eqIfPresent(JuryDO::getCompany, pageReqVO.getCompany())
                    .eqIfPresent(JuryDO::getJob, pageReqVO.getJob())
                    .eqIfPresent(JuryDO::getPhone, pageReqVO.getPhone())
                    .eqIfPresent(JuryDO::getAddress, pageReqVO.getAddress())
                    .betweenIfPresent(JuryDO::getCreateTime, pageReqVO.getCreateTime())
                    .in(JuryDO::getUid,uidList));
        }else {
            juryDOPageResult=juryMapper.selectPage(pageReqVO);
        }

        List<JuryRespVO> collect = juryDOPageResult.getList().stream().map(juryDO -> {
            JuryRespVO juryRespVO = BeanUtils.toBean(juryDO, JuryRespVO.class);
            Integer uid = juryDO.getUid();
            AdminUserDO adminUserDO = userMapper.selectById(uid);
            juryRespVO.setNickname(adminUserDO.getNickname());
            return juryRespVO;
        }).collect(Collectors.toList());
        // MyBatis Plus 查询
        IPage<JuryRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(juryDOPageResult.getTotal());
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    @Override
    public JuryInfoRespVO getJuryInfo(Long userId) {
        JuryDO juryDO = juryMapper.selectOne("uid", userId);
        JuryInfoRespVO juryInfoRespVO = BeanUtils.toBean(juryDO, JuryInfoRespVO.class);
        SchedulesDO schedulesDO = schedulesMapper.selectOne(
                new QueryWrapperX<SchedulesDO>()
                        .eq("deleted", 0)
                        .apply("FIND_IN_SET({0}, jury_ids)", juryDO.getId())
                        .le("start_time", LocalDateTime.now())
                        .ge("pend_time", LocalDateTime.now())
                        .orderByAsc("pstart_time")
                        .last("limit 1")
        );
        juryInfoRespVO.setNickname(userMapper.selectById(juryDO.getUid()).getNickname());
        if (!ObjectUtils.isEmpty(schedulesDO)){
//            HashMap<Integer,String> map=new HashMap();
//            schedulesDO.stream().forEach(s->{
//                map.put(s.getId(),s.getJuryIds());
//            });
//            if (!ObjectUtils.isEmpty(map)){
//                    for(Map.Entry<Integer, String> id:map.entrySet()){
//                        List<String> list= Arrays.asList(id.getValue().split(","));
//                        if (list.contains(juryInfoRespVO.getId()+"")){
//                            SchedulesDO schedulesId = schedulesDO.stream().filter(s -> s.getId().equals(id.getKey())).findFirst().get();
//                            juryInfoRespVO.setSchedulesDO(schedulesId);
//                            List<getGradingProgressListVO> progressList = this.getGradingProgressList(schedulesId.getId());
//                            if (!ObjectUtils.isEmpty(progressList))
//                                juryInfoRespVO.setGradingProgress(progressList);
//                            return juryInfoRespVO;
//                        }
//                }
//
//            }
            juryInfoRespVO.setSchedulesDO(schedulesDO);
            List<getGradingProgressListVO> progressList = this.getGradingProgressList(schedulesDO.getId());
            if (!ObjectUtils.isEmpty(progressList)){
                juryInfoRespVO.setGradingProgress(progressList);
            }
        }
        return juryInfoRespVO;

    }
    public List<getGradingProgressListVO> getGradingProgressList(Integer id) {
        SchedulesDO schedulesDO = schedulesMapper.selectById(id);
        String juryIds = schedulesDO.getJuryIds();
        String[] split = juryIds.split(",");
        List<JuryDO> juryDOS = juryMapper.selectBatchIds(Arrays.asList(split));
        List<getGradingProgressListVO> getGradingProgressListVOList=new ArrayList<>();
        juryDOS.forEach(juryDO -> {
            Integer uid = juryDO.getUid();
            //评委姓名
            String nickname = userMapper.selectById(uid).getNickname();
            //进度百分比
            List<WorksGradeDO> worksGradeDOS = worksGradeMapper.getA(schedulesDO.getId(),juryDO.getId());
            long count = worksGradeDOS.stream()
                    .filter(worksGradeDO -> worksGradeDO.getGrade() != null)
                    .count();
            getGradingProgressListVO g1=new getGradingProgressListVO();
            g1.setNickname(nickname);
            g1.setPresent(BigDecimal.ZERO);
            // 计算grade不为空的对象占比，并使用BigDecimal表示
            if (!ObjectUtils.isEmpty(worksGradeDOS)){
                double completionRate = (double) count / worksGradeDOS.size() * 100;
                if (!ObjectUtils.isEmpty(completionRate)){
                    g1.setPresent(BigDecimal.valueOf(completionRate));
                }
            }

            getGradingProgressListVOList.add(g1);
        });

        return getGradingProgressListVOList;
    }
}