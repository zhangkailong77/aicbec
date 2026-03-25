package com.srwasu.module.aliexpress.dal.mysql.freighttemplate;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.module.aliexpress.enums.DictTypeConstants;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo.*;

/**
 * 速卖通-物流模板 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface AliExpFreightTemplateMapper extends BaseMapperX<AliExpFreightTemplateDO> {

    default PageResult<AliExpFreightTemplateDO> selectPage(AliExpFreightTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AliExpFreightTemplateDO>()
                .eq(AliExpFreightTemplateDO::getDeleted, DictTypeConstants.ZERO)
                .eqIfPresent(AliExpFreightTemplateDO::getCreator,reqVO.getCreator())
                .likeIfPresent(AliExpFreightTemplateDO::getExpressCnhName, reqVO.getExpressCnhName())
                .likeIfPresent(AliExpFreightTemplateDO::getExpressEngName, reqVO.getExpressEngName())
                .likeIfPresent(AliExpFreightTemplateDO::getName, reqVO.getName())
                .eqIfPresent(AliExpFreightTemplateDO::getArrivalTimeType, reqVO.getArrivalTimeType())
                .eqIfPresent(AliExpFreightTemplateDO::getTeamId, reqVO.getTeamId())
                .betweenIfPresent(AliExpFreightTemplateDO::getArrivalTime, reqVO.getArrivalTime())
                .eqIfPresent(AliExpFreightTemplateDO::getArrivalDay, reqVO.getArrivalDay())
//                .eqIfPresent(AliExpFreightTemplateDO::getFreightTemplateCode, reqVO.getFreightTemplateCode())
                .eqIfPresent(AliExpFreightTemplateDO::getFreightTemplateType, reqVO.getFreightTemplateType())
                .eqIfPresent(AliExpFreightTemplateDO::getFreightPrice, reqVO.getFreightPrice())
                .likeIfPresent(AliExpFreightTemplateDO::getCreateName, reqVO.getCreateName())
                .betweenIfPresent(AliExpFreightTemplateDO::getCreateTime, reqVO.getCreateTime())
                .geIfPresent(AliExpFreightTemplateDO::getCreateTime, reqVO.getStartTime())
                .eqIfPresent(AliExpFreightTemplateDO::getIsDefault,reqVO.getIsDefault())
                .orderByDesc(AliExpFreightTemplateDO::getId));
    }

}