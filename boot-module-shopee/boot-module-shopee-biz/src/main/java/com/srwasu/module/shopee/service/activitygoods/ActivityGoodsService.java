package com.srwasu.module.shopee.service.activitygoods;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.shopee.controller.admin.activitygoods.vo.*;
import com.srwasu.module.shopee.dal.dataobject.activitygoods.ActivityGoodsDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * shopee促销关联商品 Service 接口
 *
 * @author 管理员账号
 */
public interface ActivityGoodsService {

    /**
     * 创建shopee促销关联商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivityGoods(@Valid List<ActivityGoodsSaveReqVO> createReqVO);

    /**
     * 更新shopee促销关联商品
     *
     * @param updateReqVO 更新信息
     */
    void updateActivityGoods(@Valid List<ActivityGoodsSaveReqVO> updateReqVO);

    /**
     * 删除shopee促销关联商品
     *
     * @param id 编号
     */
    void deleteActivityGoods(String id);

    /**
     * 获得shopee促销关联商品
     *
     * @param id 编号
     * @return shopee促销关联商品
     */
    List<ActivityGoodsDO> getActivityGoods(String id);

    /**
     * 获得shopee促销关联商品分页
     *
     * @param pageReqVO 分页查询
     * @return shopee促销关联商品分页
     */
    PageResult<ActivityGoodsDO> getActivityGoodsPage(ActivityGoodsPageReqVO pageReqVO);

}