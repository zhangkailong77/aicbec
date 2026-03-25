package com.srwasu.module.aliexpress.service.activity.impl;

import com.srwasu.module.aliexpress.service.activity.ActivityGoodsRefService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-店铺活动 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ActivityGoodsRefServiceImpl implements ActivityGoodsRefService {

    @Resource
    private ActivityGoodsRefMapper activityGoodsRefMapper;

    @Override
    public Long createActivityGoodsRef(ActivityGoodsRefSaveReqVO createReqVO) {
        // 插入
        ActivityGoodsRefDO activityGoodsRef = BeanUtils.toBean(createReqVO, ActivityGoodsRefDO.class);
        activityGoodsRefMapper.insert(activityGoodsRef);
        // 返回
        return activityGoodsRef.getId();
    }

    @Override
    public void updateActivityGoodsRef(ActivityGoodsRefSaveReqVO updateReqVO) {
        // 校验存在
        validateActivityGoodsRefExists(updateReqVO.getId());
        // 更新
        ActivityGoodsRefDO updateObj = BeanUtils.toBean(updateReqVO, ActivityGoodsRefDO.class);
        activityGoodsRefMapper.updateById(updateObj);
    }

    @Override
    public void deleteActivityGoodsRef(Long id) {
        // 校验存在
        validateActivityGoodsRefExists(id);
        // 删除
        activityGoodsRefMapper.deleteById(id);
    }

    private void validateActivityGoodsRefExists(Long id) {
        if (activityGoodsRefMapper.selectById(id) == null) {
            throw exception(ACTIVITY_GOODS_REF_NOT_EXISTS);
        }
    }

    @Override
    public ActivityGoodsRefDO getActivityGoodsRef(Long id) {
        return activityGoodsRefMapper.selectById(id);
    }

    @Override
    public PageResult<ActivityGoodsRefDO> getActivityGoodsRefPage(ActivityGoodsRefPageReqVO pageReqVO) {
        return activityGoodsRefMapper.selectPage(pageReqVO);
    }

}