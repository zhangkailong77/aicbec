package com.srwasu.module.race.service.teachers;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.race.controller.admin.teachers.vo.*;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 指导老师表	 Service 接口
 *
 * @author 评委2
 */
public interface TeachersService {

    /**
     * 创建指导老师表	
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTeachers(@Valid TeachersSaveReqVO createReqVO);

    /**
     * 更新指导老师表	
     *
     * @param updateReqVO 更新信息
     */
    void updateTeachers(@Valid TeachersSaveReqVO updateReqVO);

    /**
     * 删除指导老师表	
     *
     * @param id 编号
     */
    void deleteTeachers(Integer id);

    /**
     * 获得指导老师表	
     *
     * @param id 编号
     * @return 指导老师表	
     */
    TeachersDO getTeachers(Integer id);

    /**
     * 获得指导老师表	分页
     *
     * @param pageReqVO 分页查询
     * @return 指导老师表	分页
     */
    PageResult<TeachersDO> getTeachersPage(TeachersPageReqVO pageReqVO);

}