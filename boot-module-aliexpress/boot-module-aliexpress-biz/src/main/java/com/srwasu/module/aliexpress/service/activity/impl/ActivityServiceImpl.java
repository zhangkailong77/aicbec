package com.srwasu.module.aliexpress.service.activity.impl;

import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.dal.mysql.sellerinfo.SellerInfoMapper;
import com.srwasu.module.aliexpress.service.activity.ActivityService;
import com.srwasu.module.aliexpress.service.activity.impl.handler.ActivityHandlerFactory;
import com.srwasu.module.aliexpress.service.activity.impl.handler.ActivityTemplate;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityMapper;

import javax.annotation.Resource;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * 速卖通-店铺活动 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class ActivityServiceImpl implements ActivityService {

    @Resource
    private ActivityMapper activityMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private SellerInfoMapper sellerInfoMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createActivity(ActivitySaveReqVO createReqVO) {
        // 插入
        ActivityDO activity = BeanUtils.toBean(createReqVO, ActivityDO.class);
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        ActivityTemplate handler = ActivityHandlerFactory.getInvokeHandler(createReqVO.getType().toString());
        handler.beforeAdd(createReqVO);
        activity.setCreator(user.getId().toString());
        activity.setCreateName(user.getNickname());
        // 默认未开始
        activity.setStatus(0);
        LocalDateTime activeBeginTime = activity.getActiveBeginTime();
        LocalDateTime activeEndTime = activity.getActiveEndTime();
        if (activeBeginTime.isBefore(LocalDateTime.now())) {
            activity.setStatus(1);
        }
        if (activeEndTime.isBefore(LocalDateTime.now())) {
            activity.setStatus(2);
        }
        if(user.getDeptId()!=101){
            activity.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }
        activityMapper.insert(activity);
        createReqVO.setId(activity.getId());

        handler.addActivityAfter(createReqVO);
        // 返回
        return activity.getId();
    }

    @Override
    public void updateActivity(ActivitySaveReqVO updateReqVO) {
        // 校验存在
        validateActivityExists(updateReqVO.getId());
        // 更新
        ActivityDO updateObj = BeanUtils.toBean(updateReqVO, ActivityDO.class);
        // 默认未开始
        updateObj.setStatus(0);
        LocalDateTime activeBeginTime = updateObj.getActiveBeginTime();
        LocalDateTime activeEndTime = updateObj.getActiveEndTime();
        if (activeBeginTime.compareTo(LocalDateTime.now()) > 0) {
            updateObj.setStatus(1);
        }
        if (activeEndTime.compareTo(LocalDateTime.now()) < 0) {
            updateObj.setStatus(2);
        }
        activityMapper.updateById(updateObj);
    }

    @Override
    public void deleteActivity(Long id) {
        // 校验存在
        validateActivityExists(id);
        // 删除
        activityMapper.deleteById(id);
    }

    @Override
    public PageResult<ActivityGoodsRefRespVO> getActivityGoods(ActivityPageReqVO pageReqVO) {
        // 如果没有type参数 取default默认处理
        ActivityTemplate handler = ActivityHandlerFactory.getInvokeHandler(Optional.ofNullable(pageReqVO.getType().toString()).orElse("default"));
        return handler.activityGoodsRefList(pageReqVO);
    }

    private void validateActivityExists(Long id) {
        if (activityMapper.selectById(id) == null) {
            throw exception(ACTIVITY_NOT_EXISTS);
        }
    }

    @Override
    public ActivityDO getActivity(Long id) {
        ActivityDO activityDO = activityMapper.selectById(id);
        if(Objects.isNull(activityDO)){
            throw exception(ACTIVITY_NOT_EXISTS);
        }
        if (activityDO.getActiveBeginTime().isAfter(LocalDateTime.now())) {
            activityDO.setStatus(0);
        }
        if (activityDO.getActiveBeginTime().isBefore(LocalDateTime.now())) {
            activityDO.setStatus(1);
        }
        if (activityDO.getActiveEndTime().isBefore(LocalDateTime.now())) {
            activityDO.setStatus(2);
        }

        return activityDO;
    }


    @Override
    public PageResult<ActivityDO> getActivityPage(ActivityPageReqVO pageReqVO) {
        AdminUserRespDTO user = adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
        if (user.getDeptId()==101){
            pageReqVO.setCreator(user.getId());
        }else{
            Date startTime = sellerInfoMapper.getStartTimeByUid(user.getId());
            pageReqVO.setStartTime(startTime);
            pageReqVO.setTeamId(sellerInfoMapper.selectTeamId(user.getId()));
        }

        PageResult<ActivityDO> activityDOPageResult = activityMapper.selectPage(pageReqVO);
        List<ActivityDO> list = activityDOPageResult.getList();
        list.forEach(activity -> {
            LocalDateTime activeBeginTime = activity.getActiveBeginTime();
            LocalDateTime activeEndTime = activity.getActiveEndTime();
            if (activeBeginTime.isAfter(LocalDateTime.now())) {
                activity.setStatus(0);
            }
            if (activeBeginTime.isBefore(LocalDateTime.now())) {
                activity.setStatus(1);
            }
            if (activeEndTime.isBefore(LocalDateTime.now())) {
                activity.setStatus(2);
            }
        });
        if(CollectionUtils.isNotEmpty(list)){
            activityMapper.updateBatch(list);
        }
        activityDOPageResult.setList(list);
        return activityDOPageResult;
    }

}