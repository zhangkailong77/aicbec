package com.srwasu.module.b2b.service.freighttemplate;

import com.srwasu.module.b2b.controller.admin.freighttemplate.vo.B2BFreightTemplatePageReqVO;
import com.srwasu.module.b2b.controller.admin.freighttemplate.vo.B2BFreightTemplateSaveReqVO;
import com.srwasu.module.b2b.dal.dataobject.freighttemplate.B2BFreightTemplateDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b-运费模板 Service 接口
 *
 * @author BOOT源码
 */
public interface B2BFreightTemplateService {

    /**
     * 创建b2b-运费模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFreightTemplate(@Valid B2BFreightTemplateSaveReqVO createReqVO);

    /**
     * 更新b2b-运费模板
     *
     * @param updateReqVO 更新信息
     */
    void updateFreightTemplate(@Valid B2BFreightTemplateSaveReqVO updateReqVO);

    /**
     * 删除b2b-运费模板
     *
     * @param id 编号
     */
    void deleteFreightTemplate(Long id);

    /**
     * 获得b2b-运费模板
     *
     * @param id 编号
     * @return b2b-运费模板
     */
    B2BFreightTemplateDO getFreightTemplate(Long id);

    /**
     * 获得b2b-运费模板分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-运费模板分页
     */
    PageResult<B2BFreightTemplateDO> getFreightTemplatePage(B2BFreightTemplatePageReqVO pageReqVO);

}