package com.srwasu.module.b2b.dal.mysql.businessopportunity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.controller.admin.businessopportunity.vo.BusinessOpportunityPageReqVO;
import com.srwasu.module.b2b.dal.dataobject.businessopportunity.BusinessOpportunityDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * b2b-rfq商机信息 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface BusinessOpportunityMapper extends BaseMapperX<BusinessOpportunityDO> {

    default PageResult<BusinessOpportunityDO> selectPage(BusinessOpportunityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BusinessOpportunityDO>()
                .eqIfPresent(BusinessOpportunityDO::getComid, reqVO.getComid())
                .likeIfPresent(BusinessOpportunityDO::getProductName, reqVO.getProductName())
                .eqIfPresent(BusinessOpportunityDO::getContent, reqVO.getContent())
                .eqIfPresent(BusinessOpportunityDO::getQuotationSeat, reqVO.getQuotationSeat())
                .eqIfPresent(BusinessOpportunityDO::getSurplusQuotationSeat, reqVO.getSurplusQuotationSeat())
                .eqIfPresent(BusinessOpportunityDO::getCategoryIds, reqVO.getCategoryIds())
                .eqIfPresent(BusinessOpportunityDO::getCategoryNames, reqVO.getCategoryNames())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseType, reqVO.getPurchaseType())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseTypeOrther, reqVO.getPurchaseTypeOrther())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseTypeCustomized, reqVO.getPurchaseTypeCustomized())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseTypeCustomizedOrther, reqVO.getPurchaseTypeCustomizedOrther())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseObjective, reqVO.getPurchaseObjective())
                .eqIfPresent(BusinessOpportunityDO::getPurchaseObjectiveOrther, reqVO.getPurchaseObjectiveOrther())
                .eqIfPresent(BusinessOpportunityDO::getNum, reqVO.getNum())
                .eqIfPresent(BusinessOpportunityDO::getPieces, reqVO.getPieces())
                .eqIfPresent(BusinessOpportunityDO::getTradeTerms, reqVO.getTradeTerms())
                .eqIfPresent(BusinessOpportunityDO::getMaxBudget, reqVO.getMaxBudget())
                .eqIfPresent(BusinessOpportunityDO::getPriceType, reqVO.getPriceType())
                .eqIfPresent(BusinessOpportunityDO::getDetails, reqVO.getDetails())
                .eqIfPresent(BusinessOpportunityDO::getFiles, reqVO.getFiles())
                .eqIfPresent(BusinessOpportunityDO::getFilesTwo, reqVO.getFilesTwo())
                .eqIfPresent(BusinessOpportunityDO::getMail, reqVO.getMail())
                .eqIfPresent(BusinessOpportunityDO::getDestinationCountryId, reqVO.getDestinationCountryId())
                .eqIfPresent(BusinessOpportunityDO::getDestinationCountry, reqVO.getDestinationCountry())
                .eqIfPresent(BusinessOpportunityDO::getDestinationCountryImg, reqVO.getDestinationCountryImg())
                .eqIfPresent(BusinessOpportunityDO::getDeliveryDay, reqVO.getDeliveryDay())
                .eqIfPresent(BusinessOpportunityDO::getStatus, reqVO.getStatus())
                .eqIfPresent(BusinessOpportunityDO::getIntegrity, reqVO.getIntegrity())
                .eqIfPresent(BusinessOpportunityDO::getPayType, reqVO.getPayType())
                .eqIfPresent(BusinessOpportunityDO::getWhiteNo, reqVO.getWhiteNo())
                .likeIfPresent(BusinessOpportunityDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(BusinessOpportunityDO::getEmail, reqVO.getEmail())
                .eqIfPresent(BusinessOpportunityDO::getCompanyTel, reqVO.getCompanyTel())
                .eqIfPresent(BusinessOpportunityDO::getPersonCharge, reqVO.getPersonCharge())
                .eqIfPresent(BusinessOpportunityDO::getPersonImg, reqVO.getPersonImg())
                .eqIfPresent(BusinessOpportunityDO::getSign, reqVO.getSign())
                .eqIfPresent(BusinessOpportunityDO::getIsExist, reqVO.getIsExist())
                .betweenIfPresent(BusinessOpportunityDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(BusinessOpportunityDO::getOverTime, reqVO.getOverTime())
                .likeIfPresent(BusinessOpportunityDO::getPersonalName, reqVO.getPersonalName())
                .eqIfPresent(BusinessOpportunityDO::getAvatar, reqVO.getAvatar())
                .orderByDesc(BusinessOpportunityDO::getId));
    }

}