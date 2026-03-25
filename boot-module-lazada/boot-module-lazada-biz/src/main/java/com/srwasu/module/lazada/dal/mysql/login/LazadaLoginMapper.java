package com.srwasu.module.lazada.dal.mysql.login;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.lazada.dal.dataobject.login.LazadaLoginDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.lazada.controller.admin.login.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * lazada卖家中心登录 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface LazadaLoginMapper extends BaseMapperX<LazadaLoginDO> {

    default PageResult<LazadaLoginDO> selectPage(LoginPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LazadaLoginDO>()
                .betweenIfPresent(LazadaLoginDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LazadaLoginDO::getUid, reqVO.getUid())
                .eqIfPresent(LazadaLoginDO::getPhone, reqVO.getPhone())
                .eqIfPresent(LazadaLoginDO::getPassword, reqVO.getPassword())
                .eqIfPresent(LazadaLoginDO::getScheduleId, reqVO.getScheduleId())
                .eqIfPresent(LazadaLoginDO::getMoney, reqVO.getMoney())
                .orderByDesc(LazadaLoginDO::getId));
    }

    Integer selectSellInfo(@Param("id") Long id);
}