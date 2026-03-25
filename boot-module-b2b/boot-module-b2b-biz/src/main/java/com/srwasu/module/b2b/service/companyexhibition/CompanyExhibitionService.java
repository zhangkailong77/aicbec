package com.srwasu.module.b2b.service.companyexhibition;


import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionPageReqVO;
import com.srwasu.module.b2b.controller.admin.companyexhibition.vo.CompanyExhibitionSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.companyexhibition.CompanyExhibitionDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 公司展会 Service 接口
 *
 * @author BOOT源码
 */
public interface CompanyExhibitionService {

    /**
     * 创建公司展会
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCompanyExhibition(@Valid List<CompanyExhibitionSaveReqVO> createReqVO);

    /**
     * 更新公司展会
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyExhibition(@Valid List<CompanyExhibitionSaveReqVO> updateReqVO);

    /**
     * 删除公司展会
     *
     * @param id 编号
     */
    void deleteCompanyExhibition(Long id);

    /**
     * 获得公司展会
     *
     * @param id 编号
     * @return 公司展会
     */
    List<CompanyExhibitionDO> getCompanyExhibition(String id);

    /**
     * 获得公司展会分页
     *
     * @param pageReqVO 分页查询
     * @return 公司展会分页
     */
    PageResult<CompanyExhibitionDO> getCompanyExhibitionPage(CompanyExhibitionPageReqVO pageReqVO);

}