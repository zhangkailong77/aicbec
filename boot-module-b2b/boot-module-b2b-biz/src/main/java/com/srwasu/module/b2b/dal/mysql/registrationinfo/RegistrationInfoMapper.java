package com.srwasu.module.b2b.dal.mysql.registrationinfo;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.registrationinfo.RegistrationInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.registrationinfo.vo.*;

/**
 * b2b-AV认证 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface RegistrationInfoMapper extends BaseMapperX<RegistrationInfoDO> {

    default PageResult<RegistrationInfoDO> selectPage(RegistrationInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RegistrationInfoDO>()
                .eqIfPresent(RegistrationInfoDO::getEmail, reqVO.getEmail())
                .eqIfPresent(RegistrationInfoDO::getComid, reqVO.getComid())
                .likeIfPresent(RegistrationInfoDO::getEnterpriseRegName, reqVO.getEnterpriseRegName())
                .likeIfPresent(RegistrationInfoDO::getEnterpriseRegEnglishName, reqVO.getEnterpriseRegEnglishName())
                .eqIfPresent(RegistrationInfoDO::getRegCountry, reqVO.getRegCountry())
                .eqIfPresent(RegistrationInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(RegistrationInfoDO::getAddressEnglish, reqVO.getAddressEnglish())
                .eqIfPresent(RegistrationInfoDO::getRegCapitalMoneyType, reqVO.getRegCapitalMoneyType())
                .eqIfPresent(RegistrationInfoDO::getRegCapitalMoney, reqVO.getRegCapitalMoney())
                .eqIfPresent(RegistrationInfoDO::getLegalPerson, reqVO.getLegalPerson())
                .eqIfPresent(RegistrationInfoDO::getLegalPersonEnglish, reqVO.getLegalPersonEnglish())
//                .betweenIfPresent(RegistrationInfoDO::getLicenseStartTime, reqVO.getLicenseStartTime())
//                .betweenIfPresent(RegistrationInfoDO::getLicenseEnTime, reqVO.getLicenseEnTime())
                .eqIfPresent(RegistrationInfoDO::getBusinessLicenseImg, reqVO.getBusinessLicenseImg())
                .eqIfPresent(RegistrationInfoDO::getBusinessCountry, reqVO.getBusinessCountry())
                .eqIfPresent(RegistrationInfoDO::getBusinessAddress, reqVO.getBusinessAddress())
                .eqIfPresent(RegistrationInfoDO::getBusinessAddressEnglish, reqVO.getBusinessAddressEnglish())
                .eqIfPresent(RegistrationInfoDO::getUploadBusinessSiteCertificate, reqVO.getUploadBusinessSiteCertificate())
                .eqIfPresent(RegistrationInfoDO::getLessor, reqVO.getLessor())
                .eqIfPresent(RegistrationInfoDO::getTenantry, reqVO.getTenantry())
                .eqIfPresent(RegistrationInfoDO::getLeaseCertificate, reqVO.getLeaseCertificate())
                .likeIfPresent(RegistrationInfoDO::getCertifierName, reqVO.getCertifierName())
                .eqIfPresent(RegistrationInfoDO::getCertifierNameEnglish, reqVO.getCertifierNameEnglish())
                .eqIfPresent(RegistrationInfoDO::getCertifierSex, reqVO.getCertifierSex())
                .eqIfPresent(RegistrationInfoDO::getCardType, reqVO.getCardType())
                .eqIfPresent(RegistrationInfoDO::getCardNumber, reqVO.getCardNumber())
                .eqIfPresent(RegistrationInfoDO::getCertifierPhone, reqVO.getCertifierPhone())
                .eqIfPresent(RegistrationInfoDO::getCertifierTel, reqVO.getCertifierTel())
                .eqIfPresent(RegistrationInfoDO::getCertifierEmail, reqVO.getCertifierEmail())
                .eqIfPresent(RegistrationInfoDO::getCertifierPosition, reqVO.getCertifierPosition())
                .eqIfPresent(RegistrationInfoDO::getDepartment, reqVO.getDepartment())
                .eqIfPresent(RegistrationInfoDO::getCertifierPositionEnglish, reqVO.getCertifierPositionEnglish())
                .eqIfPresent(RegistrationInfoDO::getDepartmentEnglish, reqVO.getDepartmentEnglish())
                .eqIfPresent(RegistrationInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RegistrationInfoDO::getId));
    }

}