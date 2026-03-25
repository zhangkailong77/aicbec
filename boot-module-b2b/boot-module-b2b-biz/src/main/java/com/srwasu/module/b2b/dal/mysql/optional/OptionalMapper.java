package com.srwasu.module.b2b.dal.mysql.optional;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.Optional.OptionalDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.optional.vo.*;

import java.util.Arrays;

/**
 * b2b-关键字 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface OptionalMapper extends BaseMapperX<OptionalDO> {

    default PageResult<OptionalDO> selectPage(OptionalPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OptionalDO>()
                .eqIfPresent(OptionalDO::getInclination, reqVO.getInclination())
                .eqIfPresent(OptionalDO::getInclinationProposal, reqVO.getInclinationProposal())
                .eqIfPresent(OptionalDO::getPotentialQuantity, reqVO.getPotentialQuantity())
                .eqIfPresent(OptionalDO::getPromoteId, reqVO.getPromoteId())
                .eqIfPresent(OptionalDO::getRecommendationReasons, reqVO.getRecommendationReasons())
                .eqIfPresent(OptionalDO::getTitle, reqVO.getTitle())
                .eqIfPresent(OptionalDO::getIsSelect, reqVO.getIsSelect())
                .eqIfPresent(OptionalDO::getType, reqVO.getType())
                .eqIfPresent(OptionalDO::getSection, reqVO.getSection())
                .betweenIfPresent(OptionalDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OptionalDO::getId));
    }

}