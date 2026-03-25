package com.srwasu.module.b2b.dal.mysql.promotionkeywords;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.promotionkeywords.PromotionKeywordsDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.promotionkeywords.vo.*;

/**
 * b2b-外贸直通车-关键字 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface PromotionKeywordsMapper extends BaseMapperX<PromotionKeywordsDO> {

    default PageResult<PromotionKeywordsDO> selectPage(PromotionKeywordsPageReqVO reqVO) {
        LambdaQueryWrapperX<PromotionKeywordsDO> wrapperX = new LambdaQueryWrapperX<PromotionKeywordsDO>()
                .eqIfPresent(PromotionKeywordsDO::getClickRate, reqVO.getClickRate())
                .eqIfPresent(PromotionKeywordsDO::getCompetitivePower, reqVO.getCompetitivePower())
                .eqIfPresent(PromotionKeywordsDO::getCost, reqVO.getCost())
                .eqIfPresent(PromotionKeywordsDO::getExposure, reqVO.getExposure())
                .eqIfPresent(PromotionKeywordsDO::getHeat, reqVO.getHeat())
                .eqIfPresent(PromotionKeywordsDO::getHits, reqVO.getHits())
                .eqIfPresent(PromotionKeywordsDO::getKeyword, reqVO.getKeyword())
                .eqIfPresent(PromotionKeywordsDO::getOffer, reqVO.getOffer())
                .eqIfPresent(PromotionKeywordsDO::getOfferAvg, reqVO.getOfferAvg())
                .eqIfPresent(PromotionKeywordsDO::getPromoteId, reqVO.getPromoteId())
                .eqIfPresent(PromotionKeywordsDO::getRanking, reqVO.getRanking())
                .eqIfPresent(PromotionKeywordsDO::getRankingAvg, reqVO.getRankingAvg())
                .eqIfPresent(PromotionKeywordsDO::getScore, reqVO.getScore())
                .eqIfPresent(PromotionKeywordsDO::getSpuNum, reqVO.getSpuNum())
                .eqIfPresent(PromotionKeywordsDO::getState, reqVO.getState())
                .betweenIfPresent(PromotionKeywordsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionKeywordsDO::getId);
        return selectPage(reqVO,wrapperX);
    }


}