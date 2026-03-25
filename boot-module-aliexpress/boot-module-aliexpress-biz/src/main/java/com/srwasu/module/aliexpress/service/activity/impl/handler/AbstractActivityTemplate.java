package com.srwasu.module.aliexpress.service.activity.impl.handler;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import com.srwasu.framework.mybatis.core.util.MyBatisUtils;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.goods.GoodsImgRefMapper;
import com.srwasu.module.system.api.user.AdminUserApi;
import com.srwasu.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.*;

/**
 * @author Star
 * @date 2024年01月23日 14:46
 */
@Component
public abstract class AbstractActivityTemplate implements ActivityTemplate {
    @Resource
    AdminUserApi adminUserApi;

    @Override
    public void beforeAdd(ActivitySaveReqVO reqVO) {
        LocalDateTime activeBeginTime = reqVO.getActiveBeginTime();
        LocalDateTime activeEndTime = reqVO.getActiveEndTime();
        if(Objects.isNull(activeBeginTime)||Objects.isNull(activeEndTime)){
            throw exception(BEGIN_END_TIME_NOT_EXISTS);
        }
        if(activeBeginTime.isAfter(activeEndTime) ||activeBeginTime.equals(activeEndTime)){
            throw exception(START_TIME_CANNOT_LATER_END_TIME);
        }

    }
// 兜底


    @Resource
    private ActivityGoodsRefMapper activityGoodsRefMapper;
    @Resource
    private GoodsImgRefMapper goodsImgRefMapper;

    public AdminUserRespDTO currentUser() {
        return adminUserApi.getUser(SecurityFrameworkUtils.getLoginUserId());
    }

    @Override
    public PageResult<ActivityGoodsRefRespVO> activityGoodsRefList(ActivityPageReqVO activityDO) {
        IPage<ActivityGoodsRefRespVO> mpPage = MyBatisUtils.buildPage(activityDO);
        IPage<ActivityGoodsRefRespVO> goodsRefRespVOS = activityGoodsRefMapper.queryActivityGoods(mpPage, activityDO.getId());
        List<ActivityGoodsRefRespVO> records = goodsRefRespVOS.getRecords();
        records.forEach(item->{
            item.setGoodsFirImg(goodsImgRefMapper.queryGoodsFirstImg(item.getGoodsId().toString()));
        });
        return new PageResult<ActivityGoodsRefRespVO>(goodsRefRespVOS.getRecords(), goodsRefRespVOS.getTotal());
    }

    @Override
    public void addActivityAfter(ActivitySaveReqVO reqVO) {
        AdminUserRespDTO user = currentUser();
        List<ActivityGoodsRefSaveReqVO> activityProductRefList = Optional.ofNullable(reqVO.getActivityProductRefList()).orElse(new ArrayList<>());
        List<ActivityGoodsRefDO> collect = activityProductRefList.stream().map(refSaveReqVO -> {
            ActivityGoodsRefDO refDO = BeanUtils.toBean(refSaveReqVO, ActivityGoodsRefDO.class);
            refDO.setActivityId(reqVO.getId());
            refDO.setGoodsId(refSaveReqVO.getGoodsId());
            refDO.setCreator(user.getId().toString());
            refDO.setCreateName(user.getNickname());
            return refDO;
        }).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            activityGoodsRefMapper.insertBatch(collect);
        }
    }


}
