package com.srwasu.module.race.dal.mysql.teachers;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.race.dal.dataobject.teachers.TeachersDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.race.controller.admin.teachers.vo.*;

/**
 * 指导老师表	 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface TeachersMapper extends BaseMapperX<TeachersDO> {

    default PageResult<TeachersDO> selectPage(TeachersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TeachersDO>()
                .likeIfPresent(TeachersDO::getName, reqVO.getName())
                .eqIfPresent(TeachersDO::getPhone, reqVO.getPhone())
                .eqIfPresent(TeachersDO::getJob, reqVO.getJob())
                .betweenIfPresent(TeachersDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TeachersDO::getTeamId, reqVO.getTeamId())
                .orderByDesc(TeachersDO::getId));
    }

}