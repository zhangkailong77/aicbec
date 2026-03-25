package com.srwasu.module.lazada.service.activitygoods;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.lazada.controller.admin.activitygoods.vo.*;
import com.srwasu.module.lazada.dal.dataobject.activitygoods.LazadaActivityGoodsDO;
import com.srwasu.framework.common.pojo.PageResult;

/**
 * lazada促销关联商品 Service 接口
 *
 * @author 管理员账号
 */
public interface LazadaActivityGoodsService {

    /**
     * 创建lazada促销关联商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createActivityGoods(@Valid List<ActivityGoodsSaveReqVO> createReqVO);

    /**
     * 更新lazada促销关联商品
     *
     * @param updateReqVO 更新信息
     */
    void updateActivityGoods(@Valid List<ActivityGoodsSaveReqVO> updateReqVO);

    /**
     * 删除lazada促销关联商品
     *
     * @param id 编号
     */
    void deleteActivityGoods(String id);

    /**
     * 获得lazada促销关联商品
     *
     * @param id 编号
     * @return lazada促销关联商品
     */
    List<LazadaActivityGoodsDO> getActivityGoods(String id);

    /**
     * 获得lazada促销关联商品分页
     *
     * @param pageReqVO 分页查询
     * @return lazada促销关联商品分页
     */
    PageResult<LazadaActivityGoodsDO> getActivityGoodsPage(ActivityGoodsPageReqVO pageReqVO);

}