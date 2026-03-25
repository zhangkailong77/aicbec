package com.srwasu.module.b2b.dal.mysql.opportunityquotation;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.srwasu.framework.mybatis.core.mapper.BaseMapperX;
import com.srwasu.module.b2b.dal.dataobject.opportunityquotation.OpportunityQuotationDO;
import org.apache.ibatis.annotations.Mapper;
import com.srwasu.module.b2b.controller.admin.opportunityquotation.vo.*;

/**
 * b2b -商机-报价单关系 Mapper
 *
 * @author BOOT源码
 */
@Mapper
public interface OpportunityQuotationMapper extends BaseMapperX<OpportunityQuotationDO> {

    default PageResult<OpportunityQuotationDO> selectPage(OpportunityQuotationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OpportunityQuotationDO>()
                .eqIfPresent(OpportunityQuotationDO::getRfqPriceQuotationIds, reqVO.getRfqPriceQuotationIds())
                .eqIfPresent(OpportunityQuotationDO::getBusinessOpportunityId, reqVO.getBusinessOpportunityId())
                .betweenIfPresent(OpportunityQuotationDO::getCreateDate, reqVO.getCreateDate())
                .orderByDesc(OpportunityQuotationDO::getId));
    }

}