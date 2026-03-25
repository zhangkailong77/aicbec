package com.srwasu.module.b2b.dal.mysql.companyoverseasbranch;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.*;

/**
 * 海外办事处 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface CompanyOverseasBranchMapper extends BaseMapperX<CompanyOverseasBranchDO> {

    default PageResult<CompanyOverseasBranchDO> selectPage(CompanyOverseasBranchPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CompanyOverseasBranchDO>()
                .eqIfPresent(CompanyOverseasBranchDO::getComid, reqVO.getComid())
                .eqIfPresent(CompanyOverseasBranchDO::getExportCapacityId, reqVO.getExportCapacityId())
                .eqIfPresent(CompanyOverseasBranchDO::getCountry, reqVO.getCountry())
                .eqIfPresent(CompanyOverseasBranchDO::getProvince, reqVO.getProvince())
                .eqIfPresent(CompanyOverseasBranchDO::getCity, reqVO.getCity())
                .eqIfPresent(CompanyOverseasBranchDO::getStreetAddress, reqVO.getStreetAddress())
                .eqIfPresent(CompanyOverseasBranchDO::getContactTel, reqVO.getContactTel())
                .eqIfPresent(CompanyOverseasBranchDO::getFunctional, reqVO.getFunctional())
                .eqIfPresent(CompanyOverseasBranchDO::getPersonInCharge, reqVO.getPersonInCharge())
                .eqIfPresent(CompanyOverseasBranchDO::getWorkPersonNum, reqVO.getWorkPersonNum())
                .eqIfPresent(CompanyOverseasBranchDO::getLeaseCertificateImg, reqVO.getLeaseCertificateImg())
                .eqIfPresent(CompanyOverseasBranchDO::getOfficeImg, reqVO.getOfficeImg())
                .betweenIfPresent(CompanyOverseasBranchDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CompanyOverseasBranchDO::getId));
    }

}