package com.srwasu.module.aliexpress.service.activity;

import java.util.*;

import com.srwasu.module.aliexpress.controller.admin.activity.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.activity.ActivityGoodsRefDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-店铺活动 Service 接口
 *
 * @author BOOT源码
 */
public interface ActivityGoodsRefService {

    /**
     * 创建速卖通-店铺活动
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivityGoodsRef(@Valid ActivityGoodsRefSaveReqVO createReqVO);

    /**
     * 更新速卖通-店铺活动
     *
     * @param updateReqVO 更新信息
     */
    void updateActivityGoodsRef(@Valid ActivityGoodsRefSaveReqVO updateReqVO);

    /**
     * 删除速卖通-店铺活动
     *
     * @param id 编号
     */
    void deleteActivityGoodsRef(Long id);

    /**
     * 获得速卖通-店铺活动
     *
     * @param id 编号
     * @return 速卖通-店铺活动
     */
    ActivityGoodsRefDO getActivityGoodsRef(Long id);

    /**
     * 获得速卖通-店铺活动分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-店铺活动分页
     */
    PageResult<ActivityGoodsRefDO> getActivityGoodsRefPage(ActivityGoodsRefPageReqVO pageReqVO);

}