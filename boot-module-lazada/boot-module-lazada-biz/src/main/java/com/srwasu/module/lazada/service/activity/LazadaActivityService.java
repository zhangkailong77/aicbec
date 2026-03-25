package com.srwasu.module.lazada.service.activity;

import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.activity.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activity.LazadaActivityDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada折扣 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaActivityService {

    /**
     * 创建lazada折扣
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivity(@Valid ActivitySaveReqVO createReqVO);

    /**
     * 更新lazada折扣
     *
     * @param updateReqVO 更新信息
     */
    void updateActivity(@Valid ActivitySaveReqVO updateReqVO);

    /**
     * 删除lazada折扣
     *
     * @param id 编号
     */
    void deleteActivity(Long id);

    /**
     * 获得lazada折扣
     *
     * @param id 编号
     * @return lazada折扣
     */
    LazadaActivityDO getActivity(Long id);

    /**
     * 获得lazada折扣分页
     *
     * @param pageReqVO 分页查询
     * @return lazada折扣分页
     */
    PageResult<LazadaActivityDO> getActivityPage(ActivityPageReqVO pageReqVO);

}