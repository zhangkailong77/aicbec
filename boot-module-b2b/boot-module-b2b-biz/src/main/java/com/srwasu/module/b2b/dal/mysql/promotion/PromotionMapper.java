package com.srwasu.module.b2b.dal.mysql.promotion;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.promotion.PromotionDO;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.promotion.vo.*;

/**
 * b2b-P4P外贸直通车 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface PromotionMapper extends BaseMapperX<PromotionDO> {

    default PageResult<PromotionDO> selectPage(PromotionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionDO>()
                .eqIfPresent(PromotionDO::getAppTilt, reqVO.getAppTilt())
                .betweenIfPresent(PromotionDO::getAutoUpdate, reqVO.getAutoUpdate())
                .eqIfPresent(PromotionDO::getAutoUpdateRule, reqVO.getAutoUpdateRule())
                .eqIfPresent(PromotionDO::getBidType, reqVO.getBidType())
                .eqIfPresent(PromotionDO::getBitGrabbingFlow, reqVO.getBitGrabbingFlow())
                .eqIfPresent(PromotionDO::getCategory, reqVO.getCategory())
                .eqIfPresent(PromotionDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(PromotionDO::getClickRate, reqVO.getClickRate())
                .eqIfPresent(PromotionDO::getClickVolume, reqVO.getClickVolume())
                .eqIfPresent(PromotionDO::getComId, reqVO.getComId())
                .eqIfPresent(PromotionDO::getDayBudget, reqVO.getDayBudget())
                .eqIfPresent(PromotionDO::getDayBudgetSwitch, reqVO.getDayBudgetSwitch())
                .eqIfPresent(PromotionDO::getExposure, reqVO.getExposure())
                .eqIfPresent(PromotionDO::getExtendedMatch, reqVO.getExtendedMatch())
                .eqIfPresent(PromotionDO::getIsAdopt, reqVO.getIsAdopt())
                .eqIfPresent(PromotionDO::getIsInner, reqVO.getIsInner())
                .eqIfPresent(PromotionDO::getIsSpuWorkBench, reqVO.getIsSpuWorkBench())
                .eqIfPresent(PromotionDO::getKeywordsNum, reqVO.getKeywordsNum())
                .eqIfPresent(PromotionDO::getManualBidding, reqVO.getManualBidding())
                .eqIfPresent(PromotionDO::getMarketingType, reqVO.getMarketingType())
                .eqIfPresent(PromotionDO::getMultilingual, reqVO.getMultilingual())
                .eqIfPresent(PromotionDO::getPremiumCoefficient, reqVO.getPremiumCoefficient())
                .eqIfPresent(PromotionDO::getProductNum, reqVO.getProductNum())
                .eqIfPresent(PromotionDO::getPromoteKeywordDos, reqVO.getPromoteKeywordDos())
                .eqIfPresent(PromotionDO::getPromoteSpuDos, reqVO.getPromoteSpuDos())
                .eqIfPresent(PromotionDO::getShieldingWords, reqVO.getShieldingWords())
                .eqIfPresent(PromotionDO::getSmartImg, reqVO.getSmartImg())
                .eqIfPresent(PromotionDO::getSmartTitle, reqVO.getSmartTitle())
                .eqIfPresent(PromotionDO::getSpend, reqVO.getSpend())
                .eqIfPresent(PromotionDO::getSpendAvg, reqVO.getSpendAvg())
                .eqIfPresent(PromotionDO::getSpendReality, reqVO.getSpendReality())
                .eqIfPresent(PromotionDO::getSpuRange, reqVO.getSpuRange())
                .eqIfPresent(PromotionDO::getState, reqVO.getState())
                .eqIfPresent(PromotionDO::getTargetRanking, reqVO.getTargetRanking())
                .eqIfPresent(PromotionDO::getTitle, reqVO.getTitle())
                .eqIfPresent(PromotionDO::getType, reqVO.getType())
                .eqIfPresent(PromotionDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(PromotionDO::getCreateTime,reqVO.getBeginTime(),reqVO.getEndTime())
                .orderByDesc(PromotionDO::getId));
    }

}