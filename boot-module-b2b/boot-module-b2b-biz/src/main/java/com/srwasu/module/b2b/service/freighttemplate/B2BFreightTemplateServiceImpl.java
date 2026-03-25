package com.srwasu.module.b2b.service.freighttemplate;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.freighttemplate.vo.*;
import com.srwasu.module.b2b.dal.dataobject.freighttemplate.B2BFreightTemplateDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.freighttemplate.B2BFreightTemplateMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-运费模板 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class B2BFreightTemplateServiceImpl implements B2BFreightTemplateService {

    @Resource
    private B2BFreightTemplateMapper b2BFreightTemplateMapper;

    @Override
    public Long createFreightTemplate(B2BFreightTemplateSaveReqVO createReqVO) {
        // 插入
        B2BFreightTemplateDO freightTemplate = BeanUtils.toBean(createReqVO, B2BFreightTemplateDO.class);
        b2BFreightTemplateMapper.insert(freightTemplate);
        // 返回
        return freightTemplate.getId();
    }

    @Override
    public void updateFreightTemplate(B2BFreightTemplateSaveReqVO updateReqVO) {
        // 校验存在
        validateFreightTemplateExists(updateReqVO.getId());
        // 更新
        B2BFreightTemplateDO updateObj = BeanUtils.toBean(updateReqVO, B2BFreightTemplateDO.class);
        b2BFreightTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteFreightTemplate(Long id) {
        // 校验存在
        validateFreightTemplateExists(id);
        // 删除
        b2BFreightTemplateMapper.deleteById(id);
    }

    private void validateFreightTemplateExists(Long id) {
        if (b2BFreightTemplateMapper.selectById(id) == null) {
            throw exception(B2B_FREIGHT_TEMPLATE_NOT_EXISTS);
        }
    }

    @Override
    public B2BFreightTemplateDO getFreightTemplate(Long id) {
        return b2BFreightTemplateMapper.selectById(id);
    }

    @Override
    public PageResult<B2BFreightTemplateDO> getFreightTemplatePage(B2BFreightTemplatePageReqVO pageReqVO) {
        return b2BFreightTemplateMapper.selectPage(pageReqVO);
    }

}