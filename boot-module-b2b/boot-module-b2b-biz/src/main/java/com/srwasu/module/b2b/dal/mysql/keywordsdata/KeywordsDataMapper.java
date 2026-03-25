package com.srwasu.module.b2b.dal.mysql.keywordsdata;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.keywordsdata.KeywordsDataDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.keywordsdata.vo.*;

/**
 * b2b-外贸直通车关键字数据 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface KeywordsDataMapper extends BaseMapperX<KeywordsDataDO> {

    default PageResult<KeywordsDataDO> selectPage(KeywordsDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<KeywordsDataDO>()
                .eqIfPresent(KeywordsDataDO::getKeyword, reqVO.getKeyword())
                .eqIfPresent(KeywordsDataDO::getSearchCount, reqVO.getSearchCount())
                .eqIfPresent(KeywordsDataDO::getPurchaseCompetition, reqVO.getPurchaseCompetition())
                .eqIfPresent(KeywordsDataDO::getReservePrice, reqVO.getReservePrice())
                .eqIfPresent(KeywordsDataDO::getSearchHot, reqVO.getSearchHot())
                .eqIfPresent(KeywordsDataDO::getBuyCount, reqVO.getBuyCount())
                .eqIfPresent(KeywordsDataDO::getPriceAvg, reqVO.getPriceAvg())
                .eqIfPresent(KeywordsDataDO::getSpuTitle, reqVO.getSpuTitle())
                .eqIfPresent(KeywordsDataDO::getSpuImg, reqVO.getSpuImg())
                .eqIfPresent(KeywordsDataDO::getSpuId, reqVO.getSpuId())
                .eqIfPresent(KeywordsDataDO::getScore, reqVO.getScore())
                .eqIfPresent(KeywordsDataDO::getInPromote, reqVO.getInPromote())
                .eqIfPresent(KeywordsDataDO::getReasons, reqVO.getReasons())
                .orderByDesc(KeywordsDataDO::getId));
    }

}