package com.srwasu.module.b2b.dal.mysql.sitecertification;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationPageReqVO;
import com.srwasu.module.b2b.dal.dataobject.sitecertification.SiteCertificationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 公司实地认证 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface SiteCertificationMapper extends BaseMapperX<SiteCertificationDO> {

    default PageResult<SiteCertificationDO> selectPage(SiteCertificationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SiteCertificationDO>()
                .eqIfPresent(SiteCertificationDO::getEmail, reqVO.getEmail())
                .eqIfPresent(SiteCertificationDO::getComid, reqVO.getComid())
                .likeIfPresent(SiteCertificationDO::getEnterpriseRegName, reqVO.getEnterpriseRegName())
                .likeIfPresent(SiteCertificationDO::getEnterpriseRegEnglishName, reqVO.getEnterpriseRegEnglishName())
                .eqIfPresent(SiteCertificationDO::getCompanyType, reqVO.getCompanyType())
                .eqIfPresent(SiteCertificationDO::getLegalPerson, reqVO.getLegalPerson())
                .eqIfPresent(SiteCertificationDO::getAddress, reqVO.getAddress())
                .eqIfPresent(SiteCertificationDO::getRegCapitalMoney, reqVO.getRegCapitalMoney())
                .betweenIfPresent(SiteCertificationDO::getLicenseStartTime, reqVO.getLicenseStartTime())
                .betweenIfPresent(SiteCertificationDO::getLicenseEndTime, reqVO.getLicenseEndTime())
                .eqIfPresent(SiteCertificationDO::getBusinessLicenseImg, reqVO.getBusinessLicenseImg())
                .eqIfPresent(SiteCertificationDO::getBusinessAddress, reqVO.getBusinessAddress())
                .eqIfPresent(SiteCertificationDO::getAddressEnglish, reqVO.getAddressEnglish())
                .eqIfPresent(SiteCertificationDO::getBusinessAddressEnglish, reqVO.getBusinessAddressEnglish())
                .likeIfPresent(SiteCertificationDO::getCertifierName, reqVO.getCertifierName())
                .eqIfPresent(SiteCertificationDO::getCertifierPhone, reqVO.getCertifierPhone())
                .eqIfPresent(SiteCertificationDO::getCertifierEmail, reqVO.getCertifierEmail())
                .eqIfPresent(SiteCertificationDO::getCertifierPosition, reqVO.getCertifierPosition())
                .eqIfPresent(SiteCertificationDO::getDepartment, reqVO.getDepartment())
                .orderByDesc(SiteCertificationDO::getId));
    }

}
