package com.srwasu.module.aliexpress.service.activity.impl.handler;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityGoodsRefMapper;
import com.srwasu.module.aliexpress.dal.mysql.activity.ActivityMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.aliexpress.enums.ErrorCodeConstants.RELATED_GOODS_NOT_EXISTS;

/**
 * @author Star
 * @date 2024年01月23日 14:50
 * 全店铺打折活动处理逻辑
 * TODO 先使用父类提供的逻辑 后期如果各种类型活动逻辑不一样再做修改
 */
@Component
public class StorewideDiscountHandler extends AbstractActivityTemplate implements ActivityTemplate {


    @Override
    public void beforeAdd(ActivitySaveReqVO reqVO) {
        super.beforeAdd(reqVO);
    }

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
        ActivityHandlerFactory.register("2", this);
    }
}
