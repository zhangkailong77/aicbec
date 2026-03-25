package com.srwasu.module.aliexpress.service.buyerinfo;

import java.util.*;
import com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.buyerinfo.BuyerInfoDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

import javax.validation.Valid;

/**
 * 速卖通-买家信息 Service 接口
 *
 * @author BOOT源码
 */
public interface BuyerInfoService {

    /**
     * 创建速卖通-买家信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBuyerInfo(@Valid BuyerInfoSaveReqVO createReqVO);

    /**
     * 更新速卖通-买家信息
     *
     * @param updateReqVO 更新信息
     */
    void updateBuyerInfo(@Valid BuyerInfoSaveReqVO updateReqVO);

    /**
     * 删除速卖通-买家信息
     *
     * @param id 编号
     */
    void deleteBuyerInfo(Long id);

    /**
     * 获得速卖通-买家信息
     *
     * @param id 编号
     * @return 速卖通-买家信息
     */
    BuyerInfoDO getBuyerInfo(Long id);

    /**
     * 获得速卖通-买家信息分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-买家信息分页
     */
    PageResult<BuyerInfoDO> getBuyerInfoPage(BuyerInfoPageReqVO pageReqVO);

}