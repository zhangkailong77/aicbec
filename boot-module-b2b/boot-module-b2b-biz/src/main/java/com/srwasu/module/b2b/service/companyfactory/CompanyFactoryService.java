package com.srwasu.module.b2b.service.companyfactory;

import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactoryPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyfactory.vo.CompanyFactorySaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyfactory.CompanyFactoryDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 公司合作厂家 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyFactoryService {

    /**
     * 创建公司合作厂家
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCompanyFactory(@Valid List<CompanyFactorySaveReqVO> createReqVO);

    /**
     * 更新公司合作厂家
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyFactory(@Valid List<CompanyFactorySaveReqVO> updateReqVO);

    /**
     * 删除公司合作厂家
     *
     * @param id 编号
     */
    void deleteCompanyFactory(Long id);

    /**
     * 获得公司合作厂家
     *
     * @param id 编号
     * @return 公司合作厂家
     */
    List<CompanyFactoryDO> getCompanyFactory(String id);

    /**
     * 获得公司合作厂家分页
     *
     * @param pageReqVO 分页查询
     * @return 公司合作厂家分页
     */
    PageResult<CompanyFactoryDO> getCompanyFactoryPage(CompanyFactoryPageReqVO pageReqVO);

}