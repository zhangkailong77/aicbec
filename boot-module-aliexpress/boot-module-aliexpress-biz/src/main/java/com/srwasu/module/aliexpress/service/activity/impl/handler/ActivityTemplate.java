package com.srwasu.module.aliexpress.service.activity.impl.handler;

import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.ActivityGoodsRefRespVO;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.ActivityPageReqVO;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.ActivityRespVO;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.ActivitySaveReqVO;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import org.springframework.beans.factory.InitializingBean;

/**
 * @author Star
 * @date 2024年01月23日 14:41
 */
public interface ActivityTemplate extends InitializingBean {


    void beforeAdd(ActivitySaveReqVO reqVO);

    void addActivityAfter(ActivitySaveReqVO reqVO);

    PageResult<ActivityGoodsRefRespVO> activityGoodsRefList(ActivityPageReqVO activityDO);
}
