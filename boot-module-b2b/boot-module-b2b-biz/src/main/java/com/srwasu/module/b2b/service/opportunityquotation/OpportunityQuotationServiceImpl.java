package com.srwasu.module.b2b.service.opportunityquotation;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.opportunityquotation.vo.*;
import com.srwasu.module.b2b.dal.dataobject.opportunityquotation.OpportunityQuotationDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.opportunityquotation.OpportunityQuotationMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b -商机-报价单关系 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class OpportunityQuotationServiceImpl implements OpportunityQuotationService {

    @Resource
    private OpportunityQuotationMapper opportunityQuotationMapper;

    @Override
    public Long createOpportunityQuotation(OpportunityQuotationSaveReqVO createReqVO) {
        // 插入
        OpportunityQuotationDO opportunityQuotation = BeanUtils.toBean(createReqVO, OpportunityQuotationDO.class);
        opportunityQuotationMapper.insert(opportunityQuotation);
        // 返回
        return opportunityQuotation.getId();
    }

    @Override
    public void updateOpportunityQuotation(OpportunityQuotationSaveReqVO updateReqVO) {
        // 校验存在
        validateOpportunityQuotationExists(updateReqVO.getId());
        // 更新
        OpportunityQuotationDO updateObj = BeanUtils.toBean(updateReqVO, OpportunityQuotationDO.class);
        opportunityQuotationMapper.updateById(updateObj);
    }

    @Override
    public void deleteOpportunityQuotation(Long id) {
        // 校验存在
        validateOpportunityQuotationExists(id);
        // 删除
        opportunityQuotationMapper.deleteById(id);
    }

    private void validateOpportunityQuotationExists(Long id) {
        if (opportunityQuotationMapper.selectById(id) == null) {
            throw exception(B2B_OPPORTUNITY_QUOTATION_NOT_EXISTS);
        }
    }

    @Override
    public OpportunityQuotationDO getOpportunityQuotation(Long id) {
        return opportunityQuotationMapper.selectById(id);
    }

    @Override
    public PageResult<OpportunityQuotationDO> getOpportunityQuotationPage(OpportunityQuotationPageReqVO pageReqVO) {
        return opportunityQuotationMapper.selectPage(pageReqVO);
    }

}