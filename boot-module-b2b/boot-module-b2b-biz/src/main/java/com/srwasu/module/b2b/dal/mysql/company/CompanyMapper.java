package com.srwasu.module.b2b.dal.mysql.company;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.controller.admin.company.vo.CompanyPageReqVO;
import com.srwasu.module.b2b.dal.dataobject.company.CompanyDO;
import org.apache.ibatis.annotations.Mapper;


/**
 * 公司基本信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyMapper extends BaseMapperX<CompanyDO> {

    default PageResult<CompanyDO> selectPage(CompanyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyDO>()
                .likeIfPresent(CompanyDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(CompanyDO::getCountry, reqVO.getCountry())
                .eqIfPresent(CompanyDO::getAddress, reqVO.getAddress())
                .eqIfPresent(CompanyDO::getArea, reqVO.getArea())
                .eqIfPresent(CompanyDO::getBusinessModel, reqVO.getBusinessModel())
                .eqIfPresent(CompanyDO::getMainBusiness, reqVO.getMainBusiness())
                .eqIfPresent(CompanyDO::getBusinessProduct, reqVO.getBusinessProduct())
                .eqIfPresent(CompanyDO::getCompanyRegYear, reqVO.getCompanyRegYear())
                .eqIfPresent(CompanyDO::getStaffNum, reqVO.getStaffNum())
                .eqIfPresent(CompanyDO::getCompanyWebsite, reqVO.getCompanyWebsite())
                .likeIfPresent(CompanyDO::getEnglishName, reqVO.getEnglishName())
                .eqIfPresent(CompanyDO::getOfficeSpace, reqVO.getOfficeSpace())
                .eqIfPresent(CompanyDO::getAdvantages, reqVO.getAdvantages())
                .eqIfPresent(CompanyDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CompanyDO::getTeamFactoryId, reqVO.getTeamFactoryId())
                .eqIfPresent(CompanyDO::getCustomerCase, reqVO.getCustomerCase())
                .eqIfPresent(CompanyDO::getOverseasBranch, reqVO.getOverseasBranch())
                .eqIfPresent(CompanyDO::getCompanyLogo, reqVO.getCompanyLogo())
                .eqIfPresent(CompanyDO::getCompanyDetails, reqVO.getCompanyDetails())
                .eqIfPresent(CompanyDO::getCompanyDisplayImage, reqVO.getCompanyDisplayImage())
                .eqIfPresent(CompanyDO::getCompanyExhibition, reqVO.getCompanyExhibition())
                .eqIfPresent(CompanyDO::getManagementModel, reqVO.getManagementModel())
                .eqIfPresent(CompanyDO::getCreator, reqVO.getCreator())
                .orderByDesc(CompanyDO::getId));
    }

}