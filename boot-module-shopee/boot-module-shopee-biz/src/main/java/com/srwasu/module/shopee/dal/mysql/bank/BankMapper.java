package com.srwasu.module.shopee.dal.mysql.bank;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.shopee.dal.dataobject.bank.BankDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.shopee.controller.admin.bank.vo.*;

/**
 * shopee-银行账户 Mapper
 *
 * @author 管理员账号
 */
@Mapper
public interface BankMapper extends BaseMapperX<BankDO> {

    default PageResult<BankDO> selectPage(BankPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BankDO>()
                .eqIfPresent(BankDO::getSId, reqVO.getSId())
                .eqIfPresent(BankDO::getBankCount, reqVO.getBankCount())
                .likeIfPresent(BankDO::getBankName, reqVO.getBankName())
                .eqIfPresent(BankDO::getBankNum, reqVO.getBankNum())
                .eqIfPresent(BankDO::getMoney, reqVO.getMoney())
                .betweenIfPresent(BankDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(BankDO::getFlag, reqVO.getFlag())
                .orderByDesc(BankDO::getId));
    }

}