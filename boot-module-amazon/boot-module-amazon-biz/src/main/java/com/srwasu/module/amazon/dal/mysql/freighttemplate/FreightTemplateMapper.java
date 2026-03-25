package com.srwasu.module.amazon.dal.mysql.freighttemplate;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.freighttemplate.vo.FreightTemplatePageReqVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplate.FreightTemplateDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 运费模板 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface FreightTemplateMapper extends BaseMapperX<FreightTemplateDO> {

    default PageResult<FreightTemplateDO> selectPage(FreightTemplatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FreightTemplateDO>()
                .eqIfPresent(FreightTemplateDO::getTitle, reqVO.getTitle())
                .eqIfPresent(FreightTemplateDO::getPlaceOfDelivery, reqVO.getPlaceOfDelivery())
                .eqIfPresent(FreightTemplateDO::getPlaceOfDeliveryCode, reqVO.getPlaceOfDeliveryCode())
                .eqIfPresent(FreightTemplateDO::getSupportLogisticsMode, reqVO.getSupportLogisticsMode())
                .eqIfPresent(FreightTemplateDO::getSolution, reqVO.getSolution())
                .eqIfPresent(FreightTemplateDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(FreightTemplateDO::getRate, reqVO.getRate())
                .eqIfPresent(FreightTemplateDO::getOptimizationDirectMining, reqVO.getOptimizationDirectMining())
                .eqIfPresent(FreightTemplateDO::getOptimizationDedicatedLine, reqVO.getOptimizationDedicatedLine())
                .eqIfPresent(FreightTemplateDO::getStandardDirectMining, reqVO.getStandardDirectMining())
                .eqIfPresent(FreightTemplateDO::getStandardDedicatedLine, reqVO.getStandardDedicatedLine())
                .eqIfPresent(FreightTemplateDO::getEconomicsDirectMining, reqVO.getEconomicsDirectMining())
                .eqIfPresent(FreightTemplateDO::getEconomicsDedicatedLine, reqVO.getEconomicsDedicatedLine())
                .eqIfPresent(FreightTemplateDO::getSmallBagDirectMining, reqVO.getSmallBagDirectMining())
                .eqIfPresent(FreightTemplateDO::getSmallBagDedicatedLine, reqVO.getSmallBagDedicatedLine())
                .betweenIfPresent(FreightTemplateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FreightTemplateDO::getId));
    }

}
