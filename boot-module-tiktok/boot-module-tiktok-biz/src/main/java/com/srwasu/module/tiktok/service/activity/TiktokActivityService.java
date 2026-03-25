package com.srwasu.module.tiktok.service.activity;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityPageReqVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivityRespVO;
import com.srwasu.module.tiktok.controller.admin.activity.vo.ActivitySaveReqVO;

import javax.validation.Valid;

/**
 * tiktok促销活动 Service 接口
 *
 * @author 管理员账号
 */
public interface TiktokActivityService {

    /**
     * 创建tiktok促销活动
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivity(@Valid ActivitySaveReqVO createReqVO);

    /**
     * 更新tiktok促销活动
     *
     * @param updateReqVO 更新信息
     */
    void updateActivity(@Valid ActivitySaveReqVO updateReqVO);

    /**
     * 删除tiktok促销活动
     *
     * @param id 编号
     */
    void deleteActivity(Long id);

    /**
     * 获得tiktok促销活动
     *
     * @param id 编号
     * @return tiktok促销活动
     */
    ActivityRespVO getActivity(Long id);

    /**
     * 获得tiktok促销活动分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok促销活动分页
     */
    PageResult<ActivityRespVO> getActivityPage(ActivityPageReqVO pageReqVO);

}