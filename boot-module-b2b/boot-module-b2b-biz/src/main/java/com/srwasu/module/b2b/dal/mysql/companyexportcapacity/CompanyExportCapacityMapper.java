package com.srwasu.module.b2b.dal.mysql.companyexportcapacity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.*;

/**
 * 公司外贸出口能力 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyExportCapacityMapper extends BaseMapperX<CompanyExportCapacityDO> {

    default PageResult<CompanyExportCapacityDO> selectPage(CompanyExportCapacityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyExportCapacityDO>()
                .eqIfPresent(CompanyExportCapacityDO::getComid, reqVO.getComid())
                .eqIfPresent(CompanyExportCapacityDO::getSalesAmount, reqVO.getSalesAmount())
                .eqIfPresent(CompanyExportCapacityDO::getExportRatio, reqVO.getExportRatio())
                .eqIfPresent(CompanyExportCapacityDO::getTopProportion, reqVO.getTopProportion())
                .eqIfPresent(CompanyExportCapacityDO::getProportion, reqVO.getProportion())
                .eqIfPresent(CompanyExportCapacityDO::getExportYears, reqVO.getExportYears())
                .eqIfPresent(CompanyExportCapacityDO::getIsAddCaseCustomers, reqVO.getIsAddCaseCustomers())
                .eqIfPresent(CompanyExportCapacityDO::getDepartmentStaff, reqVO.getDepartmentStaff())
                .eqIfPresent(CompanyExportCapacityDO::getIsCross, reqVO.getIsCross())
                .eqIfPresent(CompanyExportCapacityDO::getResearchNum, reqVO.getResearchNum())
                .eqIfPresent(CompanyExportCapacityDO::getQualityTestingNum, reqVO.getQualityTestingNum())
                .eqIfPresent(CompanyExportCapacityDO::getExportType, reqVO.getExportType())
                .eqIfPresent(CompanyExportCapacityDO::getRegistrationNo, reqVO.getRegistrationNo())
                .likeIfPresent(CompanyExportCapacityDO::getRegistrationCompanyEnglishName, reqVO.getRegistrationCompanyEnglishName())
                .eqIfPresent(CompanyExportCapacityDO::getRegistrationImg, reqVO.getRegistrationImg())
                .eqIfPresent(CompanyExportCapacityDO::getExportPort, reqVO.getExportPort())
                .betweenIfPresent(CompanyExportCapacityDO::getLeadTime, reqVO.getLeadTime())
                .eqIfPresent(CompanyExportCapacityDO::getIsOverseasBranch, reqVO.getIsOverseasBranch())
                .eqIfPresent(CompanyExportCapacityDO::getDeliveryTerms, reqVO.getDeliveryTerms())
                .eqIfPresent(CompanyExportCapacityDO::getPaymentCurrency, reqVO.getPaymentCurrency())
                .eqIfPresent(CompanyExportCapacityDO::getPayType, reqVO.getPayType())
                .eqIfPresent(CompanyExportCapacityDO::getLanguage, reqVO.getLanguage())
//                .betweenIfPresent(CompanyExportCapacityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyExportCapacityDO::getId));
    }

}