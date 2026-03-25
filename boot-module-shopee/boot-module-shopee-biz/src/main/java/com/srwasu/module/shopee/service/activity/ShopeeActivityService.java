package com.srwasu.module.shopee.service.activity;

import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.activity.vo.*;
import com.srwasu.module.shopee.dal.dataobject.shopeeactivity.ShopeeActivityDO;
import com.srwasu.framework.common.pojo.PageResult;

import java.util.List;

/**
 * 折扣 Service 接口
 *
 * @author 管理员账号
 */
public interface ShopeeActivityService {

    /**
     * 创建折扣
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivity(@Valid ShopeeActivitySaveReqVO createReqVO);

    /**
     * 更新折扣
     *
     * @param updateReqVO 更新信息
     */
    void updateActivity(@Valid List<ShopeeActivitySaveReqVO> updateReqVO);

    /**
     * 删除折扣
     *
     * @param id 编号
     */
    void deleteActivity(Integer id);

    /**
     * 获得折扣
     *
     */
    ShopeeActivityDO getActivity(Integer ids);

    /**
     * 获得折扣分页
     *
     * @param pageReqVO 分页查询
     * @return 折扣分页
     */
    PageResult<ShopeeActivityDO> getActivityPage(ShopeeActivityPageReqVO pageReqVO);

    ShopeeActivityDO getShopeeActivity(int i,long sid);
}