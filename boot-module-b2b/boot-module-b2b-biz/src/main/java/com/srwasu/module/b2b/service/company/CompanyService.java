package com.srwasu.module.b2b.service.company;

import com.srwasu.module.b2b.controller.admin.company.vo.CompanyPageReqVO;

import com.srwasu.module.b2b.controller.admin.company.vo.CompanySaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.company.CompanyDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * 公司基本信息 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyService {

    /**
     * 创建公司基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompany(@Valid CompanySaveReqVO createReqVO);

    /**
     * 更新公司基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateCompany(@Valid CompanySaveReqVO updateReqVO);

    /**
     * 删除公司基本信息
     *
     * @param id 编号
     */
    void deleteCompany(Long id);

    /**
     * 获得公司基本信息
     *
     * @param id 编号
     * @return 公司基本信息
     */
    CompanyDO getCompany(Long id);

    /**
     * 获得公司基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return 公司基本信息分页
     */
    PageResult<CompanyDO> getCompanyPage(CompanyPageReqVO pageReqVO);

}