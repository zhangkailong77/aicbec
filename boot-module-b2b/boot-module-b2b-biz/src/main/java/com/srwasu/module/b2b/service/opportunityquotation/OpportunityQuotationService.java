package com.srwasu.module.b2b.service.opportunityquotation;

import com.srwasu.module.b2b.controller.admin.opportunityquotation.vo.*;
import com.srwasu.module.b2b.dal.dataobject.opportunityquotation.OpportunityQuotationDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b -商机-报价单关系 Service 接口
 *
 * @author BOOT源码
 */
public interface OpportunityQuotationService {

    /**
     * 创建b2b -商机-报价单关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOpportunityQuotation(@Valid OpportunityQuotationSaveReqVO createReqVO);

    /**
     * 更新b2b -商机-报价单关系
     *
     * @param updateReqVO 更新信息
     */
    void updateOpportunityQuotation(@Valid OpportunityQuotationSaveReqVO updateReqVO);

    /**
     * 删除b2b -商机-报价单关系
     *
     * @param id 编号
     */
    void deleteOpportunityQuotation(Long id);

    /**
     * 获得b2b -商机-报价单关系
     *
     * @param id 编号
     * @return b2b -商机-报价单关系
     */
    OpportunityQuotationDO getOpportunityQuotation(Long id);

    /**
     * 获得b2b -商机-报价单关系分页
     *
     * @param pageReqVO 分页查询
     * @return b2b -商机-报价单关系分页
     */
    PageResult<OpportunityQuotationDO> getOpportunityQuotationPage(OpportunityQuotationPageReqVO pageReqVO);

}