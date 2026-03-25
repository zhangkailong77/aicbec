package com.srwasu.module.aliexpress.dal.mysql.account;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.account.SysAccountDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.account.vo.*;

/**
 * 速卖通-系统账户 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SysAccountMapper extends BaseMapperX<SysAccountDO> {

    default PageResult<SysAccountDO> selectPage(SysAccountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SysAccountDO>()
                .eqIfPresent(SysAccountDO::getAccountType, reqVO.getAccountType())
                .eqIfPresent(SysAccountDO::getTotalAmount, reqVO.getTotalAmount())
                .eqIfPresent(SysAccountDO::getFreezeAmount, reqVO.getFreezeAmount())
                .eqIfPresent(SysAccountDO::getUsableAmount, reqVO.getUsableAmount())
                .likeIfPresent(SysAccountDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(SysAccountDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SysAccountDO::getId));
    }

}