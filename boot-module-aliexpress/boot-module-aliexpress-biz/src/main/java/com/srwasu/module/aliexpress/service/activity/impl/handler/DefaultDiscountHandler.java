package com.srwasu.module.aliexpress.service.activity.impl.handler;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author Star
 * @date 2024年01月23日 14:50
 * 限时限量打折活动处理逻辑
 * 兜底
 * TODO 先使用父类提供的逻辑 后期如果各种类型活动逻辑不一样再做修改
 */
@Component
public class DefaultDiscountHandler extends AbstractActivityTemplate implements ActivityTemplate {


    @Override
    public void beforeAdd(ActivitySaveReqVO reqVO) {
        super.beforeAdd(reqVO);
    }

    @Resource
    private ActivityGoodsRefMapper activityGoodsRefMapper;
    @Resource
    private ActivityMapper activityMapper;

    @Override
    public void addActivityAfter(ActivitySaveReqVO reqVO) {
        super.addActivityAfter(reqVO);
    }

    @Override
    public PageResult<ActivityGoodsRefRespVO> activityGoodsRefList(ActivityPageReqVO activityDO) {
        return super.activityGoodsRefList(activityDO);
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        ActivityHandlerFactory.register("default", this);
    }
}
