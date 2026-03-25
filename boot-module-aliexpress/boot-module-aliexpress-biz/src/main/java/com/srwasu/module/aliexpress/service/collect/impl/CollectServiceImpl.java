package com.srwasu.module.aliexpress.service.collect.impl;

import com.srwasu.module.aliexpress.service.collect.CollectService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.collect.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.collect.CollectDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.collect.CollectMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-我的收藏 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class CollectServiceImpl implements CollectService {

    @Resource
    private CollectMapper collectMapper;

    @Override
    public Long createCollect(CollectSaveReqVO createReqVO) {
        // 插入
        CollectDO collect = BeanUtils.toBean(createReqVO, CollectDO.class);
        collectMapper.insert(collect);
        // 返回
        return collect.getId();
    }

    @Override
    public void updateCollect(CollectSaveReqVO updateReqVO) {
        // 校验存在
        validateCollectExists(updateReqVO.getId());
        // 更新
        CollectDO updateObj = BeanUtils.toBean(updateReqVO, CollectDO.class);
        collectMapper.updateById(updateObj);
    }

    @Override
    public void deleteCollect(Long id) {
        // 校验存在
        validateCollectExists(id);
        // 删除
        collectMapper.deleteById(id);
    }

    private void validateCollectExists(Long id) {
        if (collectMapper.selectById(id) == null) {
            throw exception(COLLECT_NOT_EXISTS);
        }
    }

    @Override
    public CollectDO getCollect(Long id) {
        return collectMapper.selectById(id);
    }

    @Override
    public PageResult<CollectDO> getCollectPage(CollectPageReqVO pageReqVO) {
        return collectMapper.selectPage(pageReqVO);
    }

}