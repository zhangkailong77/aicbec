package com.srwasu.module.race.service.teams;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.query.QueryWrapperX;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.module.aliexpress.dal.mysql.order.AliexprssOrderMapper;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsIndexVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsPageReqVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsRespVO;
import com.srwasu.module.race.controller.admin.teams.vo.TeamsSaveReqVO;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.module.race.dal.dataobject.teammenbers.TeamMenbersDO;
import com.srwasu.module.race.dal.dataobject.teams.TeamsDO;
import com.srwasu.module.race.dal.mysql.teachers.TeachersMapper;
import com.srwasu.module.race.dal.mysql.teammenbers.TeamMenbersMapper;
import com.srwasu.module.race.dal.mysql.teams.TeamsMapper;
import com.srwasu.module.system.dal.dataobject.permission.UserRoleDO;
import com.srwasu.module.system.dal.dataobject.user.AdminUserDO;
import com.srwasu.module.system.dal.mysql.permission.UserRoleMapper;
import com.srwasu.module.system.dal.mysql.user.AdminUserMapper;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 竞赛单元团队 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class TeamsServiceImpl implements TeamsService {

    @Resource
    private TeamsMapper teamsMapper;
    @Resource
    private TeachersMapper teachersMapper;
    @Resource
    private TeamMenbersMapper teamMenbersMapper;
    @Resource
    private AdminUserMapper userMapper;
    @Resource
    private UserRoleMapper userRoleMapper;
    @Resource
    private PasswordEncoder passwordEncoder;
    @Resource
    private AliexprssOrderMapper aliexprssOrderMapper;

    /**
     * 首页查询团队分布数量
     * @return {@link List}<{@link TeamsIndexVO}>
     */
    @Override
    public List<TeamsIndexVO> getIndex() {
        return teamsMapper.getCount();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean importTeams(List<TeamsRespVO> list) {
        // 判断每个团队是否有且仅有一个队长
        for (TeamsRespVO teamsRespVO : list) {
            List<TeamMenbersDO> teamMenbers = teamsRespVO.getTeamMenbers();
            if (teamMenbers == null || teamMenbers.isEmpty()) {
                throw exception(FREIGHT_TEMPLATE_EXISTS); // 至少一个队员
            }
//            long leaderCount = teamMenbers.stream()
//                    .filter(tm -> tm.getType() == 1)
//                    .count();
//            if (leaderCount != 1) {
//                throw exception(FREIGHT_TEMPLATE_NOT_EXISTS); // 至少有一个指导老师！
//            }
        }

        // 导入每个团队
        for (TeamsRespVO teamsRespVO : list) {
            TeamsSaveReqVO teamsSaveReqVO = BeanUtils.toBean(teamsRespVO, TeamsSaveReqVO.class);
            createTeams(teamsSaveReqVO);
        }

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createTeams(TeamsSaveReqVO createReqVO) {
        Set<String> seen = new HashSet<>();
        boolean hasDuplicate=false;
        if (createReqVO.getTeachers()!=null) {
             hasDuplicate = createReqVO.getTeachers().stream()
                    .map(TeachersDO::getPhone)
                    .anyMatch(field -> !seen.add(field));
        }
        Set<String> seen1 = new HashSet<>();
        boolean hasDuplicate1 = createReqVO.getTeamMenbers().stream()
                .map(TeamMenbersDO::getPhone)
                .anyMatch(field -> !seen1.add(field));
        if (hasDuplicate || hasDuplicate1) {
            throw exception(PHONE_CAN_NOT);
        }
        // 插入
        TeamsDO teams = BeanUtils.toBean(createReqVO, TeamsDO.class);

        teamsMapper.insert(teams);
        //参赛队员信息
//        List<TeamMenbersDO> teamMenbers = createReqVO.getTeamMenbers();
//        teamMenbers.forEach(teamMenbersDO -> {
//            if(teamMenbersDO.getType()==1){
//                TeamMenbersDO teamMenbersDO1 = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getPhone, teamMenbersDO.getPhone()).eq(TeamMenbersDO::getType, 1).last(" limit 1"));
//                System.out.println(teamMenbersDO1);
//                if (teamMenbersDO1!=null){
//                    throw exception(GOODS_CATEGORY_NOT_EXISTS);
//                    //用户不存在
//                }else{
//                    AdminUserDO aDo = userMapper.selectOne(new QueryWrapperX<AdminUserDO>().eq("mobile", teamMenbersDO.getPhone()));
//                    if(aDo!=null){
//                        throw exception(PHONE_IS_EXISTS);
//                    }
//                    //队长，添加用户信息
//                    AdminUserDO adminUserDO=new AdminUserDO();
//                    String newPwd = passwordEncoder.encode("123456");
//                    adminUserDO.setPassword(newPwd); //密码
//                    adminUserDO.setUsername(teamMenbersDO.getPhone());//用户名
//                    adminUserDO.setNickname(teamMenbersDO.getNickname());//昵称
//                    adminUserDO.setDeptId(100L);
//                    if(!isValidPhoneNumber(teamMenbersDO.getPhone())) {
//                        throw exception(PHONE_CAN_NOT);
//                    }else {
//                        adminUserDO.setMobile(teamMenbersDO.getPhone());//手机号
//                    }
//                    userMapper.insert(adminUserDO);
//                    Long uid = adminUserDO.getId();
//                    //插入角色关联表
//                    UserRoleDO userRoleDO = new UserRoleDO();
//                    userRoleDO.setUserId(uid);
//                    userRoleDO.setRoleId(141L);//参赛队员角色id
//                    userRoleMapper.insert(userRoleDO);
//                    //队员信息
//                    teamMenbersDO.setUid(Math.toIntExact(uid));
//                    teamMenbersDO.setTid(teams.getId());
//                    teamMenbersMapper.insert(teamMenbersDO);
//                }
//
//
//            }else {
//                TeamMenbersDO teamMenbersDO1 = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getPhone, teamMenbersDO.getPhone()).eq(TeamMenbersDO::getType, 1).last(" limit 1"));
//                if (teamMenbersDO1!=null){
//                    throw exception(GOODS_CATEGORY_NOT_EXISTS1);
//                }
//                TeamMenbersDO tm = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>()
//                        .eq(TeamMenbersDO::getPhone, teamMenbersDO.getPhone()).last(" limit 1"));
//                if (tm!=null){
//                    //存在了
//                    teamMenbersDO.setTid(teams.getId());
//                    teamMenbersMapper.insert(teamMenbersDO);
//                    //修改关联表所有的相同手机号信息
//                    teamMenbersMapper.update(new UpdateWrapper<TeamMenbersDO>()
//                            .eq("phone", teamMenbersDO.getPhone())
//                            .set("nickname",teamMenbersDO.getNickname()).set("classes",teamMenbersDO.getClasses())
//                    );
//                }else {
//                    teamMenbersDO.setTid(teams.getId());
//                    if(!isValidPhoneNumber(teamMenbersDO.getPhone())) {
//                        throw exception(PHONE_CAN_NOT);
//                    }
//                    teamMenbersMapper.insert(teamMenbersDO);
//                }
//            }
//        });
        List<TeamMenbersDO> teamMenbers = createReqVO.getTeamMenbers();
        if (teamMenbers != null) {
            for (TeamMenbersDO teamMember : teamMenbers) {
                // 检查手机号是否已存在
                AdminUserDO existingUser = userMapper.selectOne(new QueryWrapperX<AdminUserDO>()
                        .eq("mobile", teamMember.getPhone()));
                if (existingUser != null) {
                    System.out.println(teamMember.getPhone());
                    throw exception(PHONE_IS_EXISTS); // 手机号已存在
                }

                // 验证手机号有效性
                if (!isValidPhoneNumber(teamMember.getPhone())) {
                    throw exception(PHONE_CAN_NOT); // 手机号无效
                }

                // 创建新的用户
                AdminUserDO newUser = new AdminUserDO();
                newUser.setPassword(passwordEncoder.encode("123456")); // 设置默认密码
                newUser.setUsername(teamMember.getPhone()); // 使用手机号作为用户名
                newUser.setNickname(teamMember.getNickname()); // 设置昵称
                newUser.setDeptId(100L);
                newUser.setMobile(teamMember.getPhone()); // 设置手机号
                userMapper.insert(newUser);

                Long uid = newUser.getId();

                // 关联用户角色
                UserRoleDO userRole = new UserRoleDO();
                userRole.setUserId(uid);
                userRole.setRoleId(141L); // 参赛队员角色ID（根据实际情况调整）
                userRoleMapper.insert(userRole);

                // 关联队员信息
                teamMember.setUid(Math.toIntExact(uid));
                teamMember.setTid(teams.getId());
                teamMenbersMapper.insert(teamMember);
            }
        }
        //老师信息
        List<TeachersDO> teachers = createReqVO.getTeachers();
        if (teachers!=null) {
            teachers.forEach(teachersDO -> {
                TeachersDO td = teachersMapper.selectOne(new LambdaQueryWrapperX<TeachersDO>()
                        .eq(TeachersDO::getPhone, teachersDO.getPhone()).last(" limit 1"));
                if (td != null) {
                    //存在了,添加关联信息即可
                    teachersDO.setTeamId(teams.getId());
                    teachersMapper.insert(teachersDO);
                    teachersMapper.update(new UpdateWrapper<TeachersDO>()
                            .eq("phone", teachersDO.getPhone())
                            .set("name", teachersDO.getName()).set("job", teachersDO.getJob())
                    );
                } else {
                    //不存在进行插入
                    teachersDO.setTeamId(teams.getId());
                    if (!isValidPhoneNumber(teachersDO.getPhone())) {
                        throw exception(PHONE_CAN_NOT);
                    }
                    teachersMapper.insert(teachersDO);
                }

            });
        }
        // 返回
        return teams.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateTeams(TeamsSaveReqVO updateReqVO) {
        Integer tid = updateReqVO.getId();

        // 检查教师手机号重复性
        if (updateReqVO.getTeachers() != null) {
            Set<String> seenTeachers = new HashSet<>();
            boolean hasDuplicateTeachers = updateReqVO.getTeachers().stream()
                    .map(TeachersDO::getPhone)
                    .anyMatch(phone -> phone != null && !seenTeachers.add(phone));
            if (hasDuplicateTeachers) {
                throw exception(GOODS_NOT_EXISTS);
            }
        }

        // 检查队员手机号重复性
        if (updateReqVO.getTeamMenbers() != null) {
            Set<String> seenMembers = new HashSet<>();
            boolean hasDuplicateMembers = updateReqVO.getTeamMenbers().stream()
                    .map(TeamMenbersDO::getPhone)
                    .anyMatch(phone -> phone != null && !seenMembers.add(phone));
            if (hasDuplicateMembers) {
                throw exception(GOODS_NOT_EXISTS);
            }
        }

        // 校验团队是否存在
        validateTeamsExists(tid);

        // 更新团队信息
        TeamsDO updateObj = BeanUtils.toBean(updateReqVO, TeamsDO.class);
        teamsMapper.updateById(updateObj);

        // 删除现有队员的用户和角色
        List<TeamMenbersDO> existingMembers = teamMenbersMapper.selectList(new LambdaQueryWrapperX<TeamMenbersDO>()
                .eq(TeamMenbersDO::getTid, tid));
        if (existingMembers != null && !existingMembers.isEmpty()) {
            List<Integer> uids = existingMembers.stream()
                    .map(TeamMenbersDO::getUid)
                    .collect(Collectors.toList());
            if (!uids.isEmpty()) {
                userMapper.delete(new LambdaQueryWrapperX<AdminUserDO>().in(AdminUserDO::getId, uids));
                userRoleMapper.delete(new LambdaQueryWrapperX<UserRoleDO>().in(UserRoleDO::getUserId, uids));
            }
        }

        // 删除现有队员关联信息
        teamMenbersMapper.delete(new LambdaQueryWrapperX<TeamMenbersDO>()
                .eq(TeamMenbersDO::getTid, tid));

        // 处理参赛队员信息，确保所有队员都创建新的用户
        List<TeamMenbersDO> teamMenbers = updateReqVO.getTeamMenbers();
        if (teamMenbers != null) {
            for (TeamMenbersDO teamMember : teamMenbers) {
                String phone = teamMember.getPhone();
                String nickname = teamMember.getNickname();

                // 验证手机号有效性
                if (!isValidPhoneNumber(phone)) {
                    throw exception(PHONE_CAN_NOT);
                }

                // 检查手机号是否已存在于用户表中
                long count = userMapper.selectCount(new QueryWrapperX<AdminUserDO>()
                        .eq("mobile", phone));
                if (count > 0) {
                    throw exception(PHONE_IS_EXISTS);
                }

                // 创建新的用户
                AdminUserDO newUser = new AdminUserDO();
                newUser.setPassword(passwordEncoder.encode("123456")); // 设置默认密码
                newUser.setUsername(phone); // 使用手机号作为用户名
                newUser.setNickname(nickname); // 设置昵称
                newUser.setDeptId(100L); // 设置部门ID
                newUser.setMobile(phone); // 设置手机号
                userMapper.insert(newUser);

                Long uid = newUser.getId();

                // 关联用户角色（参赛队员角色ID）
                UserRoleDO userRole = new UserRoleDO();
                userRole.setUserId(uid);
                userRole.setRoleId(141L); // 参赛队员角色ID
                userRoleMapper.insert(userRole);

                // 关联队员信息
                teamMember.setUid(Math.toIntExact(uid));
                teamMember.setTid(tid);
                teamMenbersMapper.insert(teamMember);
            }
        }

        // 处理教师信息，不创建用户
        // 删除现有教师关联信息
        teachersMapper.delete(new LambdaQueryWrapperX<TeachersDO>()
                .eq(TeachersDO::getTeamId, tid));

        // 插入或更新教师信息
        List<TeachersDO> teachers = updateReqVO.getTeachers();
        if (teachers != null) {
            for (TeachersDO teacher : teachers) {
                String phone = teacher.getPhone();

                // 验证手机号有效性
                if (!isValidPhoneNumber(phone)) {
                    throw exception(PHONE_CAN_NOT);
                }

                // 检查教师是否已存在（通过手机号）
                TeachersDO existingTeacher = teachersMapper.selectOne(new LambdaQueryWrapperX<TeachersDO>()
                        .eq(TeachersDO::getPhone, phone)
                        .last("limit 1"));
                if (existingTeacher != null) {
                    // 如果教师已存在，更新其信息并关联团队
                    existingTeacher.setTeamId(tid);
                    existingTeacher.setName(teacher.getName());
                    existingTeacher.setJob(teacher.getJob());
                    teachersMapper.update(existingTeacher, new LambdaQueryWrapperX<TeachersDO>()
                            .eq(TeachersDO::getPhone, phone));
                } else {
                    // 如果教师不存在，直接插入教师信息
                    teacher.setTeamId(tid);
                    teachersMapper.insert(teacher);
                }
            }
        }
    }

    @Override
    public void deleteTeams(Integer id) {
        // 校验存在
        validateTeamsExists(id);
        // 删除
        teamsMapper.deleteById(id);
        //删除老师和关联成员信息

        teachersMapper.delete(new LambdaQueryWrapperX<TeachersDO>().eq(TeachersDO::getTeamId,id));
        //删除用户信息
        TeamMenbersDO teamMenbersDO = teamMenbersMapper.selectOne(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getTid, id).eq(TeamMenbersDO::getType, 1));
        Integer uid = teamMenbersDO.getUid();
        userMapper.delete(new LambdaQueryWrapperX<AdminUserDO>().eq(AdminUserDO::getId, uid));
        userRoleMapper.delete(new LambdaQueryWrapperX<UserRoleDO>().eq(UserRoleDO::getUserId, uid));
        teamMenbersMapper.delete(new LambdaQueryWrapperX<TeamMenbersDO>().eq(TeamMenbersDO::getTid,id));
//        //删除速卖通订单
//        aliexprssOrderMapper.delete(new LambdaQueryWrapperX<AliexprssOrderDO>().eq(AliexprssOrderDO::getCreator,uid));
    }

    private void validateTeamsExists(Integer id) {
        if (teamsMapper.selectById(id) == null) {
            throw exception(TEAMS_NOT_EXISTS);
        }
    }

    @Override
    public TeamsRespVO getTeams(Integer id) {
        TeamsRespVO teamsRespVO = BeanUtils.toBean(teamsMapper.selectById(id), TeamsRespVO.class);
        teamsRespVO.setTeamMenbers(teamMenbersMapper.selectList(new LambdaQueryWrapperX<TeamMenbersDO>()
                .eq(TeamMenbersDO::getTid, teamsRespVO.getId())));
        teamsRespVO.setTeachers(teachersMapper.selectList(new LambdaQueryWrapperX<TeachersDO>()
                .eq(TeachersDO::getTeamId, teamsRespVO.getId())));
        return teamsRespVO;
    }

    @Override
    public PageResult<TeamsRespVO> getTeamsPage(TeamsPageReqVO pageReqVO) {
        //查询出团队信息
        PageResult<TeamsDO> teamsDOPageResult = teamsMapper.selectPage(pageReqVO);
        List<TeamsRespVO> collect = teamsDOPageResult.getList().stream().map(teamsDO -> {
            TeamsRespVO teamsRespVO = BeanUtils.toBean(teamsDO, TeamsRespVO.class);
            //添加参赛学生和老师信息
            teamsRespVO.setTeachers(teachersMapper.selectList(new LambdaQueryWrapperX<TeachersDO>()
                    .eq(TeachersDO::getTeamId, teamsRespVO.getId())));
            teamsRespVO.setTeamMenbers(teamMenbersMapper.selectList(new LambdaQueryWrapperX<TeamMenbersDO>()
                    .eq(TeamMenbersDO::getTid, teamsRespVO.getId())));
            return teamsRespVO;
        }).collect(Collectors.toList());

        // MyBatis Plus 查询
        IPage<TeamsRespVO> mpPage = MyBatisUtils.buildPage(pageReqVO);
        mpPage.setRecords(collect);
        mpPage.setTotal(teamsDOPageResult.getTotal());
//        try {
        //输出例子文件
//            writeDataToExcel(collect);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
        // 转换返回
        return new PageResult<>(mpPage.getRecords(), mpPage.getTotal());
    }

    public void writeDataToExcel(HttpServletResponse response) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        String[] headers = {"团队名称", "学校", "所属省份", "教师1", "电话", "职务", "教师2", "电话", "职务",
                "队员1", "学生电话", "班级", "队员类型",
                "队员2", "电话", "班级", "队员类型",
                "队员3", "电话", "班级", "队员类型",
                "队员4", "电话", "班级", "队员类型",
                "队员5", "电话", "班级", "队员类型","学历"};

        Sheet teamSheet = workbook.createSheet("团队信息");
        Row teamHeaderRow = teamSheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            teamHeaderRow.createCell(i).setCellValue(headers[i]);
        }
        String[] data = {"某某团队", "某某学校", "某某省", "某某老师", "某某电话", "教师", "", "", "",
                "某某队员", "某某电话", "某某班", "类型0是队员，类型1是队长，一个队伍有且只有一个队长", "", "", "", "", "", "", "", "", "", "", "", "", "","","","","某某学历"};

        Row dataRow = teamSheet.createRow(1);
        for (int i = 0; i < data.length; i++) {
            dataRow.createCell(i).setCellValue(data[i]);
        }

        String filename = "团队信息例子.xlsx"; // Excel文件名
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
    public List<TeamsRespVO> readTeamsFromExcel(MultipartFile file) throws IOException {
        List<TeamsRespVO> teams = new ArrayList<>();
        DataFormatter dataFormatter = new DataFormatter();

        try (InputStream fis = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet teamSheet = workbook.getSheet("团队信息");
            if (teamSheet == null) {
                throw exception(FREIGHT_TEMPLATE_NOT_EXISTS);
            }

            for (int i = 1; i <= teamSheet.getLastRowNum(); i++) { // 从第二行开始读取（假设第一行为标题）
                Row row = teamSheet.getRow(i);
                if (row == null || row.getCell(0) == null) {
                    continue; // 跳过空行
                }

                TeamsRespVO team = new TeamsRespVO();

                // 定义列索引常量
                final int TEAM_NAME_COL = 0;
                final int TEAM_SCHOOL_COL = 1;
                final int TEAM_PROVINCE_COL = 2;
                final int TEACHERS_START_COL = 3;
                final int TEACHERS_END_COL = 9; // 3-8
                final int MEMBERS_START_COL = 9;
                final int MEMBERS_END_COL = 29; // 9-28
                final int DEGREE_COL = 29;

                // 读取团队基本信息
                team.setName(getCellValueAsString(row, TEAM_NAME_COL));
                team.setSchool(getCellValueAsString(row, TEAM_SCHOOL_COL));
                team.setProvince(getCellValueAsString(row, TEAM_PROVINCE_COL));

                // 读取教师信息
                List<TeachersDO> teachers = new ArrayList<>();
                if (row.getCell(TEACHERS_START_COL) != null) {
                    if (row.getCell(TEACHERS_START_COL).getCellType() != CellType.BLANK) {
                        String firstTeacherCell = getCellValueAsString(row, TEACHERS_START_COL);
                        if (firstTeacherCell.isEmpty()) {
                            throw exception(FREIGHT_TEMPLATE_NOT_EXISTS);
                        } else {
                            Set<String> phones = new HashSet<>();
                            int teacherCount = 0;
                            for (int j = TEACHERS_START_COL; j < TEACHERS_END_COL; j += 3) { // 每3列为一组教师信息
                                TeachersDO teachersDO = new TeachersDO();
                                String name = getCellValueAsString(row, j);
                                String phone = getCellValueAsString(row, j + 1);
                                String job = getCellValueAsString(row, j + 2);

                                if (name.isEmpty() && phone.isEmpty() && job.isEmpty()) {
                                    continue; // 跳过空教师信息
                                }

                                if (phone.isEmpty()) {
                                    throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
                                }

                                if (!isValidPhoneNumber(phone)) {
                                    throw exception(PHONE_CAN_NOT);
                                }

                                if (!phones.add(phone)) {
                                    throw exception(GOODS_NOT_EXISTS); // 重复手机号
                                }

                                teachersDO.setName(name);
                                teachersDO.setPhone(phone);
                                teachersDO.setJob(job);
                                teachers.add(teachersDO);
                                teacherCount++;
                            }
                            if (phones.size() != teacherCount) {
                                throw exception(GOODS_NOT_EXISTS); // 校验手机号唯一性
                            }
                            team.setTeachers(teachers);
                        }
                    }
                }

                // 读取学生信息
                List<TeamMenbersDO> teamMenbersDOList = new ArrayList<>();
                if (row.getCell(MEMBERS_START_COL) == null) {
                    throw exception(FREIGHT_TEMPLATE_EXISTS); // 至少一个队员
                } else {
                    String firstMemberCell = getCellValueAsString(row, MEMBERS_START_COL);
                    if (firstMemberCell.isEmpty()) {
                        throw exception(FREIGHT_TEMPLATE_EXISTS); // 至少一个队员
                    } else {
                        Set<String> phones = new HashSet<>();
                        int memberCount = 0;
                        for (int j = MEMBERS_START_COL; j < MEMBERS_END_COL; j += 4) { // 每4列为一组学生信息
                            TeamMenbersDO teamMenbersDO = new TeamMenbersDO();
                            String nickname = getCellValueAsString(row, j);
                            String phone = getCellValueAsString(row, j + 1);
                            String classes = getCellValueAsString(row, j + 2);
                            String typeStr = getCellValueAsString(row, j + 3);

                            if (nickname.isEmpty() && phone.isEmpty() && classes.isEmpty() && typeStr.isEmpty()) {
                                continue; // 跳过空学生信息
                            }

                            if (phone.isEmpty()) {
                                throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
                            }

                            if (!isValidPhoneNumber(phone)) {
                                throw exception(PHONE_CAN_NOT);
                            }

                            if (!phones.add(phone)) {
                                throw exception(GOODS_NOT_EXISTS); // 重复手机号
                            }

                            teamMenbersDO.setNickname(nickname);
                            teamMenbersDO.setPhone(phone);
                            teamMenbersDO.setClasses(classes);
                            try {
                                teamMenbersDO.setType(Integer.parseInt(typeStr));
                            } catch (NumberFormatException e) {
                                throw exception(GOODS_NOT_EXISTS); // 无效的类型
                            }
                            teamMenbersDOList.add(teamMenbersDO);
                            memberCount++;
                        }
                        if (phones.size() != memberCount) {
                            throw exception(GOODS_NOT_EXISTS); // 校验手机号唯一性
                        }
                        team.setTeamMenbers(teamMenbersDOList);
                    }
                }

                // 读取学历信息
                if (row.getCell(DEGREE_COL) == null) {
                    throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
                } else {
                    String degree = getCellValueAsString(row, DEGREE_COL);
                    if (degree.isEmpty()) {
                        throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
                    }
                    team.setDegree(degree);
                }

                teams.add(team);
            }
        }

        return teams;
    }
    private String getCellValueAsString(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex);
        if (cell == null) {
            return "";
        }
        return new DataFormatter().formatCellValue(cell).trim();
    }
//    public List<TeamsRespVO> readTeamsFromExcel(MultipartFile file) throws IOException {
//        List<TeamsRespVO> teams = new ArrayList<>();
//
//        try (InputStream fis = file.getInputStream();
//             Workbook workbook = new XSSFWorkbook(fis)) {
//            Sheet teamSheet = workbook.getSheet("团队信息");
//            for (int i = 1; i <= teamSheet.getLastRowNum(); i++) {
//                Row row = teamSheet.getRow(i);
//                if (row != null && row.getCell(0)!=null) {
//                    TeamsRespVO team = new TeamsRespVO();
//                    for (int j = 0; j < 3; j++) {
//                        setCellTypeToString(row.getCell(j));
//                    }
//                    team.setName(row.getCell(0).getStringCellValue());
//                    team.setSchool(row.getCell(1).getStringCellValue());
//                    team.setProvince(row.getCell(2).getStringCellValue());
//                    //教师信息
//                    List<TeachersDO> teachers = new ArrayList<>();
//                    if(row.getCell(3)!=null) {
//                        row.getCell(3).setCellType(CellType.STRING);
//
//                        if (row.getCell(3).getStringCellValue() == null) {
//                            throw exception(FREIGHT_TEMPLATE_NOT_EXISTS);
//                        } else {
//                            Set<String> phones = new HashSet<>();
//                            int jj = 0;
//                            for (int j = 3; j < 9; j++) {
//                                TeachersDO teachersDO = new TeachersDO();
//                                Cell cell = row.getCell(j);
//                                if (cell == null || "".equals(cell.getStringCellValue())) {
//                                    continue;
//                                }
//                                if (row.getCell(j) == null) {
//                                    throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                                }
//                                row.getCell(j).setCellType(CellType.STRING);
//                                teachersDO.setName(row.getCell(j++).getStringCellValue());
//                                row.getCell(j).setCellType(CellType.STRING);
//                                System.out.println(row.getCell(j).getStringCellValue());
//                                if (!isValidPhoneNumber(row.getCell(j).getStringCellValue())) {
//                                    throw exception(PHONE_CAN_NOT);
//                                } else {
//                                    phones.add(row.getCell(j).getStringCellValue());
//                                    jj++;
//                                    teachersDO.setPhone(row.getCell(j++).getStringCellValue());
//                                }
//                                if (row.getCell(j) == null) {
//                                    throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                                }
//                                row.getCell(j).setCellType(CellType.STRING);
//                                teachersDO.setJob(row.getCell(j).getStringCellValue());
//                                teachers.add(teachersDO);
//                            }
//                            if (phones.size() != jj) throw exception(GOODS_NOT_EXISTS);
//                            team.setTeachers(teachers);
//
//                        }
//                    }
//
//                    //学生信息
//                    List<TeamMenbersDO> teamMenbersDOList=new ArrayList<>();
//                    row.getCell(9).setCellType(CellType.STRING);
//                    if (row.getCell(9).getStringCellValue()==null){
//                        throw exception(FREIGHT_TEMPLATE_EXISTS);
//                    }
//                    else {
//                        Set<String> phones=new HashSet<>();
//                        int jj=0;
//                        for (int j = 9; j < 29; j++) {
//                            TeamMenbersDO teamMenbersDO=new TeamMenbersDO();
//                            System.out.println(j);
//                            Cell cell = row.getCell(j);
//                            if (cell == null || "".equals(cell.getStringCellValue())){
//                                continue;
//                            }
//                            if (row.getCell(j)==null){
//                                throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                            }
//                            row.getCell(j).setCellType(CellType.STRING);
//                            teamMenbersDO.setNickname(row.getCell(j++).getStringCellValue());
//                            row.getCell(j).setCellType(CellType.STRING);
//                            if(!isValidPhoneNumber(row.getCell(j).getStringCellValue())) {
//                                System.out.println(row.getCell(j));
//                                throw exception(PHONE_CAN_NOT);
//                            }else {
//                                phones.add(row.getCell(j).getStringCellValue());
//                                jj++;
//                                teamMenbersDO.setPhone(row.getCell(j++).getStringCellValue());
//                            }
//                            if (row.getCell(j)==null){
//                                throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                            }
//                            row.getCell(j).setCellType(CellType.STRING);
//                            teamMenbersDO.setClasses(row.getCell(j++).getStringCellValue());
//                            if (row.getCell(j)==null){
//                                throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                            }
//                            row.getCell(j).setCellType(CellType.STRING);
//                            teamMenbersDO.setType(Integer.valueOf(row.getCell(j).getStringCellValue()));
//                            teamMenbersDOList.add(teamMenbersDO);
//                        }
//                        System.out.println(phones);
//                        System.out.println(jj);
//                        if (phones.size()!=jj) throw exception(GOODS_NOT_EXISTS);
//                        team.setTeamMenbers(teamMenbersDOList);
//                    }
//                    //学历
//                    if (row.getCell(29)==null){
//                        throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                    }else {
//                    }
//                    //学历
//                    row.getCell(29).setCellType(CellType.STRING);
//                    if (row.getCell(29)==null){
//                        throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
//                    }else {
//                        team.setDegree(row.getCell(29).getStringCellValue());
//                    }
//                    teams.add(team);
//                }
//            }
//
//        }
//
//        return teams;
//    }



    private void setCellTypeToString(Cell cell) {
        if (cell != null) {
            cell.setCellType(CellType.STRING);
        }
    }

    public boolean isValidPhoneNumber(String phone) {
        System.out.println(phone);
        // 正则表达式匹配11位数字
        String regex = "\\d{11}";
        // 正则表达式匹配真实有效的地区运营号码格式（这里只是简单示例，实际应根据需要进行调整）
        String regex1 = "^1[3456789]\\d{9}$";

        return phone.matches(regex) && phone.matches(regex1);
    }

}