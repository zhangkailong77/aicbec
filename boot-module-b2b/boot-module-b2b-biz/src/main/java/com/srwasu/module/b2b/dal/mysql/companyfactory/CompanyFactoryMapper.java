package com.srwasu.module.b2b.dal.mysql.companyfactory;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.companyfactory.vo.*;

/**
 * 公司合作厂家 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyFactoryMapper extends BaseMapperX<CompanyFactoryDO> {

    default PageResult<CompanyFactoryDO> selectPage(CompanyFactoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyFactoryDO>()
                .eqIfPresent(CompanyFactoryDO::getComid, reqVO.getComid())
                .likeIfPresent(CompanyFactoryDO::getFactoryName, reqVO.getFactoryName())
                .eqIfPresent(CompanyFactoryDO::getContract, reqVO.getContract())
                .eqIfPresent(CompanyFactoryDO::getCooperationYears, reqVO.getCooperationYears())
                .eqIfPresent(CompanyFactoryDO::getCooperationAmount, reqVO.getCooperationAmount())
                .eqIfPresent(CompanyFactoryDO::getDetail, reqVO.getDetail())
                .betweenIfPresent(CompanyFactoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyFactoryDO::getId));
    }

}