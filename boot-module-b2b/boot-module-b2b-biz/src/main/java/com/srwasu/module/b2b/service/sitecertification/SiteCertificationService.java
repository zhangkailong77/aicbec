package com.srwasu.module.b2b.service.sitecertification;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationPageReqVO;
import com.srwasu.module.b2b.controller.admin.vo.SiteCertificationSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.sitecertification.SiteCertificationDO;

import javax.validation.Valid;

/**
 * 公司实地认证 Service 接口
 *
 * @author BOOT源码
 */
public interface SiteCertificationService {

    /**
     * 创建公司实地认证
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSiteCertification(@Valid SiteCertificationSaveReqVO createReqVO);

    /**
     * 更新公司实地认证
     *
     * @param updateReqVO 更新信息
     */
    void updateSiteCertification(@Valid SiteCertificationSaveReqVO updateReqVO);

    /**
     * 删除公司实地认证
     *
     * @param id 编号
     */
    void deleteSiteCertification(Long id);

    /**
     * 获得公司实地认证
     *
     * @param id 编号
     * @return 公司实地认证
     */
    SiteCertificationDO getSiteCertification(Long id);

    /**
     * 获得公司实地认证分页
     *
     * @param pageReqVO 分页查询
     * @return 公司实地认证分页
     */
    PageResult<SiteCertificationDO> getSiteCertificationPage(SiteCertificationPageReqVO pageReqVO);

}
