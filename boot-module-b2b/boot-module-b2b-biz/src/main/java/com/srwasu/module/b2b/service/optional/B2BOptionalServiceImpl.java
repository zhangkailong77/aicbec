package com.srwasu.module.b2b.service.optional;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.optional.vo.*;
import com.srwasu.module.b2b.dal.dataobject.Optional.OptionalDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.optional.OptionalMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * b2b-关键字 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class B2BOptionalServiceImpl implements B2BOptionalService {

    @Resource
    private OptionalMapper optionalMapper;

    @Override
    public Integer createKeywords(OptionalSaveReqVO createReqVO) {
        // 插入
        OptionalDO keywords = BeanUtils.toBean(createReqVO, OptionalDO.class);
        optionalMapper.insert(keywords);
        // 返回
        return keywords.getId();
    }

    @Override
    public void updateKeywords(OptionalSaveReqVO updateReqVO) {
        // 校验存在
        validateKeywordsExists(updateReqVO.getId());
        // 更新
        OptionalDO updateObj = BeanUtils.toBean(updateReqVO, OptionalDO.class);
        optionalMapper.updateById(updateObj);
    }

    @Override
    public void deleteKeywords(Integer id) {
        // 校验存在
        validateKeywordsExists(id);
        // 删除
        optionalMapper.deleteById(id);
    }

    private void validateKeywordsExists(Integer id) {
        if (optionalMapper.selectById(id) == null) {
//            throw exception(KEYWORDS_NOT_EXISTS);
        }
    }

    @Override
    public OptionalDO getKeywords(Integer id) {
        return optionalMapper.selectById(id);
    }

    @Override
    public PageResult<OptionalDO> getKeywordsPage(OptionalPageReqVO pageReqVO) {
        return optionalMapper.selectPage(pageReqVO);
    }

}