package com.srwasu.module.b2b.service.companyexportcapacity;

import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacityPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexportcapacity.vo.CompanyExportCapacitySaveReqVO;

import com.srwasu.module.b2b.dal.dataobject.companyexportcapacity.CompanyExportCapacityDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 公司外贸出口能力 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyExportCapacityService {

    /**
     * 创建公司外贸出口能力
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCompanyExportCapacity(@Valid List<CompanyExportCapacitySaveReqVO> createReqVO);

    /**
     * 更新公司外贸出口能力
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyExportCapacity(@Valid List<CompanyExportCapacitySaveReqVO> updateReqVO);

    /**
     * 删除公司外贸出口能力
     *
     * @param id 编号
     */
    void deleteCompanyExportCapacity(Long id);

    /**
     * 获得公司外贸出口能力
     *
     * @param id 编号
     * @return 公司外贸出口能力
     */
    List<CompanyExportCapacityDO> getCompanyExportCapacity(String id);

    /**
     * 获得公司外贸出口能力分页
     *
     * @param pageReqVO 分页查询
     * @return 公司外贸出口能力分页
     */
    PageResult<CompanyExportCapacityDO> getCompanyExportCapacityPage(CompanyExportCapacityPageReqVO pageReqVO);

}