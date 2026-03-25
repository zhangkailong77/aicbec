package com.srwasu.module.b2b.service.businessopportunity;

import com.srwasu.module.b2b.controller.admin.businessopportunity.vo.*;
import com.srwasu.module.b2b.dal.dataobject.businessopportunity.BusinessOpportunityDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b-rfq商机信息 Service 接口
 *
 * @author BOOT源码
 */
public interface BusinessOpportunityService {

    /**
     * 创建b2b-rfq商机信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createBusinessOpportunity(@Valid BusinessOpportunitySaveReqVO createReqVO);

    /**
     * 更新b2b-rfq商机信息
     *
     * @param updateReqVO 更新信息
     */
    void updateBusinessOpportunity(@Valid BusinessOpportunitySaveReqVO updateReqVO);

    /**
     * 删除b2b-rfq商机信息
     *
     * @param id 编号
     */
    void deleteBusinessOpportunity(Integer id);

    /**
     * 获得b2b-rfq商机信息
     *
     * @param id 编号
     * @return b2b-rfq商机信息
     */
    BusinessOpportunityDO getBusinessOpportunity(Integer id);

    /**
     * 获得b2b-rfq商机信息分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-rfq商机信息分页
     */
    PageResult<BusinessOpportunityDO> getBusinessOpportunityPage(BusinessOpportunityPageReqVO pageReqVO);

}