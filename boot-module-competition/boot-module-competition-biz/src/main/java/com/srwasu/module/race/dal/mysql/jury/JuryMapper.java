package com.srwasu.module.race.dal.mysql.jury;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.race.dal.dataobject.jury.JuryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.race.controller.admin.jury.vo.*;

/**
 * 用户-评委关联信息表	 Mapper
 *
 * @author 评委2
 */
@Mapper
public interface JuryMapper extends BaseMapperX<JuryDO> {

    default PageResult<JuryDO> selectPage(JuryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<JuryDO>()
                .eqIfPresent(JuryDO::getUid, reqVO.getUid())
                .eqIfPresent(JuryDO::getCompany, reqVO.getCompany())
                .eqIfPresent(JuryDO::getJob, reqVO.getJob())
                .eqIfPresent(JuryDO::getPhone, reqVO.getPhone())
                .eqIfPresent(JuryDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(JuryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(JuryDO::getId));
    }

    default PageResult<JuryDO> selectPageList(JuryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<JuryDO>()
                .eqIfPresent(JuryDO::getCompany, reqVO.getCompany())
                .eqIfPresent(JuryDO::getJob, reqVO.getJob())
                .eqIfPresent(JuryDO::getPhone, reqVO.getPhone())
                .eqIfPresent(JuryDO::getAddress, reqVO.getAddress())
                .betweenIfPresent(JuryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(JuryDO::getId));
    }

}