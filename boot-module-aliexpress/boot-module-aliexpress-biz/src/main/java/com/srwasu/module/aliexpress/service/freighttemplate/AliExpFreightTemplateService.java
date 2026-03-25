package com.srwasu.module.aliexpress.service.freighttemplate;

import com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.freighttemplate.AliExpFreightTemplateDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 速卖通-物流模板 Service 接口
 *
 * @author BOOT源码
 */
public interface AliExpFreightTemplateService {

    /**
     * 创建速卖通-物流模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createFreightTemplate(@Valid AliExpFreightTemplateSaveReqVO createReqVO);

    /**
     * 更新速卖通-物流模板
     *
     * @param updateReqVO 更新信息
     */
    void updateFreightTemplate(@Valid AliExpFreightTemplateSaveReqVO updateReqVO);

    /**
     * 删除速卖通-物流模板
     *
     * @param id 编号
     */
    void deleteFreightTemplate(Integer id);

    /**
     * 获得速卖通-物流模板
     *
     * @param id 编号
     * @return 速卖通-物流模板
     */
    AliExpFreightTemplateDO getFreightTemplate(Integer id);

    /**
     * 获得速卖通-物流模板分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-物流模板分页
     */
    PageResult<AliExpFreightTemplateDO> getFreightTemplatePage(AliExpFreightTemplatePageReqVO pageReqVO);

    Boolean freightSetDefault(Integer id, Integer defaultStr);

    List<AliExpFreightTemplateRespVO> queryFreightTemplates();
}