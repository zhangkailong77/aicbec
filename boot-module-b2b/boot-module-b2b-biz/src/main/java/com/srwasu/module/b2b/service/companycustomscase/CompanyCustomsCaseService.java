package com.srwasu.module.b2b.service.companycustomscase;

import java.util.List;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCasePageReqVO;
import com.srwasu.module.b2b.controller.admin.companycustomscase.vo.CompanyCustomsCaseSaveReqVO;

import com.srwasu.module.b2b.dal.dataobject.companycustomscase.CompanyCustomsCaseDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * 公司外贸出口能力--用户案例 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyCustomsCaseService {

    /**
     * 创建公司外贸出口能力--用户案例
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCompanyCustomsCase(@Valid List<CompanyCustomsCaseSaveReqVO> createReqVO);

    /**
     * 更新公司外贸出口能力--用户案例
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyCustomsCase(@Valid List<CompanyCustomsCaseSaveReqVO> updateReqVO);

    /**
     * 删除公司外贸出口能力--用户案例
     *
     * @param id 编号
     */
    void deleteCompanyCustomsCase(Long id);

    /**
     * 获得公司外贸出口能力--用户案例
     *
     * @param id 编号
     * @return 公司外贸出口能力--用户案例
     */
    List<CompanyCustomsCaseDO> getCompanyCustomsCase(String id);

    /**
     * 获得公司外贸出口能力--用户案例分页
     *
     * @param pageReqVO 分页查询
     * @return 公司外贸出口能力--用户案例分页
     */
    PageResult<CompanyCustomsCaseDO> getCompanyCustomsCasePage(CompanyCustomsCasePageReqVO pageReqVO);

}