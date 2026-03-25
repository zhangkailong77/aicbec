package com.srwasu.module.aliexpress.dal.mysql.account;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.account.AccountDO;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.account.vo.*;

/**
 * 速卖通-银行账户 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AccountMapper extends BaseMapperX<AccountDO> {

    default PageResult<AccountDO> selectPage(AccountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccountDO>()
                .eqIfPresent(AccountDO::getSwiftCode, reqVO.getSwiftCode())
                .likeIfPresent(AccountDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(AccountDO::getBankAccount, reqVO.getBankAccount())
                .eqIfPresent(AccountDO::getAccountType, reqVO.getAccountType())
                .eqIfPresent(AccountDO::getTotalAmount, reqVO.getTotalAmount())
                .eqIfPresent(AccountDO::getFreezeAmount, reqVO.getFreezeAmount())
                .eqIfPresent(AccountDO::getUsableAmount, reqVO.getUsableAmount())
                .likeIfPresent(AccountDO::getCreateName, reqVO.getCreateName())
                .geIfPresent(AccountDO::getCreateTime, reqVO.getStartTime())
                .eqIfPresent(AccountDO::getTeamId, reqVO.getTeamId())
                .betweenIfPresent(AccountDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AccountDO::getId));
    }

}