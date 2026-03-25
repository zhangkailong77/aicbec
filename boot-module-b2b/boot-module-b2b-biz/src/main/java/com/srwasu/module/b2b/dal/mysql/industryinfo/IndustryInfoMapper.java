package com.srwasu.module.b2b.dal.mysql.industryinfo;

import java.util.*;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.industryinfo.IndustryInfoDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.industryinfo.vo.*;

/**
 * b2b-类目数据 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface IndustryInfoMapper extends BaseMapperX<IndustryInfoDO> {

    default PageResult<IndustryInfoDO> selectPage(IndustryInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<IndustryInfoDO>()
                .eqIfPresent(IndustryInfoDO::getKeywords, reqVO.getKeywords())
//                .betweenIfPresent(IndustryInfoDO::getStartTime, reqVO.getStartTime())
//                .betweenIfPresent(IndustryInfoDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(IndustryInfoDO::getComid, reqVO.getComid())
                .eqIfPresent(IndustryInfoDO::getTitle, reqVO.getTitle())
                .likeIfPresent(IndustryInfoDO::getEnglishName, reqVO.getEnglishName())
                .eqIfPresent(IndustryInfoDO::getParentId, reqVO.getParentId())
                .eqIfPresent(IndustryInfoDO::getIconUrl, reqVO.getIconUrl())
                .eqIfPresent(IndustryInfoDO::getPicUrl, reqVO.getPicUrl())
                .eqIfPresent(IndustryInfoDO::getLevel, reqVO.getLevel())
                .eqIfPresent(IndustryInfoDO::getSortId, reqVO.getSortId())
                .eqIfPresent(IndustryInfoDO::getIsRecommend, reqVO.getIsRecommend())
                .eqIfPresent(IndustryInfoDO::getDescription, reqVO.getDescription())
//                .betweenIfPresent(IndustryInfoDO::getGmtUpdate, reqVO.getGmtUpdate())
                .eqIfPresent(IndustryInfoDO::getGmtCreate, reqVO.getGmtCreate())
                .eqIfPresent(IndustryInfoDO::getChildren, reqVO.getChildren())
                .eqIfPresent(IndustryInfoDO::getSpuList, reqVO.getSpuList())
                .orderByDesc(IndustryInfoDO::getId));
    }

}