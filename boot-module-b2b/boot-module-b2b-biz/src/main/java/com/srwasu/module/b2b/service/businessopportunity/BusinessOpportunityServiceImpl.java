package com.srwasu.module.b2b.service.businessopportunity;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.businessopportunity.vo.*;
import com.srwasu.module.b2b.dal.dataobject.businessopportunity.BusinessOpportunityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.businessopportunity.BusinessOpportunityMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-rfq商机信息 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class BusinessOpportunityServiceImpl implements BusinessOpportunityService {

    @Resource
    private BusinessOpportunityMapper businessOpportunityMapper;

    @Override
    public Integer createBusinessOpportunity(BusinessOpportunitySaveReqVO createReqVO) {
        // 插入
        BusinessOpportunityDO businessOpportunity = BeanUtils.toBean(createReqVO, BusinessOpportunityDO.class);
        businessOpportunityMapper.insert(businessOpportunity);
        // 返回
        return businessOpportunity.getId();
    }

    @Override
    public void updateBusinessOpportunity(BusinessOpportunitySaveReqVO updateReqVO) {
        // 校验存在
        validateBusinessOpportunityExists(updateReqVO.getId());
        // 更新
        BusinessOpportunityDO updateObj = BeanUtils.toBean(updateReqVO, BusinessOpportunityDO.class);
        businessOpportunityMapper.updateById(updateObj);
    }

    @Override
    public void deleteBusinessOpportunity(Integer id) {
        // 校验存在
        validateBusinessOpportunityExists(id);
        // 删除
        businessOpportunityMapper.deleteById(id);
    }

    private void validateBusinessOpportunityExists(Integer id) {
        if (businessOpportunityMapper.selectById(id) == null) {
            throw exception(B2B_BUSINESS_OPPORTUNITY_NOT_EXISTS);
        }
    }

    @Override
    public BusinessOpportunityDO getBusinessOpportunity(Integer id) {
        return businessOpportunityMapper.selectById(id);
    }

    @Override
    public PageResult<BusinessOpportunityDO> getBusinessOpportunityPage(BusinessOpportunityPageReqVO pageReqVO) {
        return businessOpportunityMapper.selectPage(pageReqVO);
    }

}