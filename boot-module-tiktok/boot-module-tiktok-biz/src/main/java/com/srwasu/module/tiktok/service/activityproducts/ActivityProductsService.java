package com.srwasu.module.tiktok.service.activityproducts;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.tiktok.controller.admin.activityproducts.vo.*;
import com.srwasu.module.tiktok.dal.dataobject.activityproducts.ActivityProductsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * tiktok促销关联商品 Service 接口
 *
 * @author 管理员账号
 */
public interface ActivityProductsService {

    /**
     * 创建tiktok促销关联商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivityProducts(@Valid ActivityProductsSaveReqVO createReqVO);

    /**
     * 更新tiktok促销关联商品
     *
     * @param updateReqVO 更新信息
     */
    void updateActivityProducts(@Valid ActivityProductsSaveReqVO updateReqVO);

    /**
     * 删除tiktok促销关联商品
     *
     * @param id 编号
     */
    void deleteActivityProducts(Long id);

    /**
     * 获得tiktok促销关联商品
     *
     * @param id 编号
     * @return tiktok促销关联商品
     */
    ActivityProductsDO getActivityProducts(Long id);

    /**
     * 获得tiktok促销关联商品分页
     *
     * @param pageReqVO 分页查询
     * @return tiktok促销关联商品分页
     */
    PageResult<ActivityProductsDO> getActivityProductsPage(ActivityProductsPageReqVO pageReqVO);

}