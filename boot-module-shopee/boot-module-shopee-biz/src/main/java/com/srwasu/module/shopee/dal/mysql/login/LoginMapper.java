package com.srwasu.module.shopee.dal.mysql.login;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.login.LoginDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.login.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 卖家中心登录 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LoginMapper extends BaseMapperX<LoginDO> {

    default PageResult<LoginDO> selectPage(LoginPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LoginDO>()
                .betweenIfPresent(LoginDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LoginDO::getUid, reqVO.getUid())
                .eqIfPresent(LoginDO::getPhone, reqVO.getPhone())
                .eqIfPresent(LoginDO::getPassword, reqVO.getPassword())
                .orderByDesc(LoginDO::getId));
    }

    Integer selectSellInfo(@Param("id") Long id);

    boolean existsByUidAndScheduleId(@Param("teamId") Long teamId, @Param("scheduleId") Integer scheduleId);

    Long selectTeamId(Long id);
}