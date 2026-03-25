package com.srwasu.module.b2b.dal.mysql.companycustomscase;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.*;

/**
 * 公司外贸出口能力--用户案例 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyCustomsCaseMapper extends BaseMapperX<CompanyCustomsCaseDO> {

    default PageResult<CompanyCustomsCaseDO> selectPage(CompanyCustomsCasePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyCustomsCaseDO>()
                .eqIfPresent(CompanyCustomsCaseDO::getComid, reqVO.getComid())
                .eqIfPresent(CompanyCustomsCaseDO::getExportCapacityId, reqVO.getExportCapacityId())
                .likeIfPresent(CompanyCustomsCaseDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(CompanyCustomsCaseDO::getCountry, reqVO.getCountry())
                .likeIfPresent(CompanyCustomsCaseDO::getProductName, reqVO.getProductName())
                .eqIfPresent(CompanyCustomsCaseDO::getYearAmount, reqVO.getYearAmount())
                .eqIfPresent(CompanyCustomsCaseDO::getCooperationImg, reqVO.getCooperationImg())
                .eqIfPresent(CompanyCustomsCaseDO::getTransactionReceipt, reqVO.getTransactionReceipt())
                .betweenIfPresent(CompanyCustomsCaseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyCustomsCaseDO::getId));
    }

}