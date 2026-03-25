package com.srwasu.module.amazon.dal.mysql.freighttemplatecarrier;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierPageReqVO;
import com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier.FreightTemplateCarrierDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 运费模板承运商 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface FreightTemplateCarrierMapper extends BaseMapperX<FreightTemplateCarrierDO> {

    default PageResult<FreightTemplateCarrierDO> selectPage(FreightTemplateCarrierPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FreightTemplateCarrierDO>()
                .eqIfPresent(FreightTemplateCarrierDO::getFreightTemplateId, reqVO.getFreightTemplateId())
                .eqIfPresent(FreightTemplateCarrierDO::getType, reqVO.getType())
                .eqIfPresent(FreightTemplateCarrierDO::getDetailConfig, reqVO.getDetailConfig())
                .eqIfPresent(FreightTemplateCarrierDO::getCarrier, reqVO.getCarrier())
                .eqIfPresent(FreightTemplateCarrierDO::getCountry, reqVO.getCountry())
                .eqIfPresent(FreightTemplateCarrierDO::getChargeType, reqVO.getChargeType())
                .eqIfPresent(FreightTemplateCarrierDO::getChargingRulesProportion, reqVO.getChargingRulesProportion())
                .eqIfPresent(FreightTemplateCarrierDO::getDeliveryTimeMin, reqVO.getDeliveryTimeMin())
                .eqIfPresent(FreightTemplateCarrierDO::getDeliveryTimeMax, reqVO.getDeliveryTimeMax())
                .betweenIfPresent(FreightTemplateCarrierDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FreightTemplateCarrierDO::getId));
    }

}
