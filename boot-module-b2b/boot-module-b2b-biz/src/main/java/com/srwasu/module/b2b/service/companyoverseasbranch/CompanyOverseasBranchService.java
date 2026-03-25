package com.srwasu.module.b2b.service.companyoverseasbranch;

import java.util.List;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyoverseasbranch.vo.CompanyOverseasBranchSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyoverseasbranch.CompanyOverseasBranchDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * 海外办事处 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyOverseasBranchService {

    /**
     * 创建海外办事处
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCompanyOverseasBranch(@Valid List<CompanyOverseasBranchSaveReqVO> createReqVO);

    /**
     * 更新海外办事处
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyOverseasBranch(@Valid List<CompanyOverseasBranchSaveReqVO> updateReqVO);

    /**
     * 删除海外办事处
     *
     * @param id 编号
     */
    void deleteCompanyOverseasBranch(Long id);

    /**
     * 获得海外办事处
     *
     * @param id 编号
     * @return 海外办事处
     */
    List<CompanyOverseasBranchDO> getCompanyOverseasBranch(String id);

    /**
     * 获得海外办事处分页
     *
     * @param pageReqVO 分页查询
     * @return 海外办事处分页
     */
    PageResult<CompanyOverseasBranchDO> getCompanyOverseasBranchPage(CompanyOverseasBranchPageReqVO pageReqVO);

}