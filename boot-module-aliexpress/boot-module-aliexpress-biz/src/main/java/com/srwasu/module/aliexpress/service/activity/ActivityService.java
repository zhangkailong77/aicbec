package com.srwasu.module.aliexpress.service.activity;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-店铺活动 Service 接口
 *
 * @author BOOT源码
 */
public interface ActivityService {

    /**
     * 创建速卖通-店铺活动
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivity(@Valid ActivitySaveReqVO createReqVO);

    /**
     * 更新速卖通-店铺活动
     *
     * @param updateReqVO 更新信息
     */
    void updateActivity(@Valid ActivitySaveReqVO updateReqVO);

    /**
     * 删除速卖通-店铺活动
     *
     * @param id 编号
     */
    void deleteActivity(Long id);

    /**
     * 获得速卖通-店铺活动
     *
     * @param id 编号
     * @return 速卖通-店铺活动
     */
    ActivityDO getActivity(Long id);

    /**
     * 获得速卖通-店铺活动分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-店铺活动分页
     */
    PageResult<ActivityDO> getActivityPage(ActivityPageReqVO pageReqVO);

    PageResult<ActivityGoodsRefRespVO> getActivityGoods(ActivityPageReqVO pageReqVO);
}