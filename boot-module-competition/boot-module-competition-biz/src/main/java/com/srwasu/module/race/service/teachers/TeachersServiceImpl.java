package com.srwasu.module.race.service.teachers;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.race.controller.admin.teachers.vo.*;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.race.dal.mysql.teachers.TeachersMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.race.enums.ErrorCodeConstants.*;

/**
 * 指导老师表	 Service 实现类
 *
 * @author 评委2
 */
@Service
@Validated
public class TeachersServiceImpl implements TeachersService {

    @Resource
    private TeachersMapper teachersMapper;

    @Override
    public Integer createTeachers(TeachersSaveReqVO createReqVO) {
        // 插入
        TeachersDO teachers = BeanUtils.toBean(createReqVO, TeachersDO.class);
        teachersMapper.insert(teachers);
        // 返回
        return teachers.getId();
    }

    @Override
    public void updateTeachers(TeachersSaveReqVO updateReqVO) {
        // 校验存在
        validateTeachersExists(updateReqVO.getId());
        // 更新
        TeachersDO updateObj = BeanUtils.toBean(updateReqVO, TeachersDO.class);
        teachersMapper.updateById(updateObj);
    }

    @Override
    public void deleteTeachers(Integer id) {
        // 校验存在
        validateTeachersExists(id);
        // 删除
        teachersMapper.deleteById(id);
    }

    private void validateTeachersExists(Integer id) {
        if (teachersMapper.selectById(id) == null) {
            throw exception(TEACHERS_NOT_EXISTS);
        }
    }

    @Override
    public TeachersDO getTeachers(Integer id) {
        return teachersMapper.selectById(id);
    }

    @Override
    public PageResult<TeachersDO> getTeachersPage(TeachersPageReqVO pageReqVO) {
        return teachersMapper.selectPage(pageReqVO);
    }

}