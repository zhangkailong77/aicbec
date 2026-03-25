package com.srwasu.module.tiktok.service.activitygift;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.activitygift.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.activitygift.ActivityGiftDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok促销活动创建赠送礼物关联 Service 接口
 *
 * @author 管理员账号
 */
public interface ActivityGiftService {

    /**
     * 创建tiktok促销活动创建赠送礼物关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createActivityGift(@Valid ActivityGiftSaveReqVO createReqVO);

    /**
     * 更新tiktok促销活动创建赠送礼物关联
     *
     * @param updateReqVO 更新信息
     */
    void updateActivityGift(@Valid ActivityGiftSaveReqVO updateReqVO);

    /**
     * 删除tiktok促销活动创建赠送礼物关联
     *
     * @param id 编号
     */
    void deleteActivityGift(Integer id);

    /**
     * 获得tiktok促销活动创建赠送礼物关联
     *
     * @param id 编号
     * @return tiktok促销活动创建赠送礼物关联
     */
    ActivityGiftDO getActivityGift(Integer id);

    /**
     * 获得tiktok促销活动创建赠送礼物关联分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok促销活动创建赠送礼物关联分页
     */
    PageResult<ActivityGiftDO> getActivityGiftPage(ActivityGiftPageReqVO pageReqVO);

}