package com.srwasu.module.b2b.service.promotion;

import java.util.*;

import com.srwasu.module.b2b.controller.admin.promotion.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotion.PromotionDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;

import javax.validation.Valid;

/**
 * b2b-P4P外贸直通车 Service 接口
 *
 * @author BOOT源码
 */
public interface PromotionService {

    /**
     * 创建b2b-P4P外贸直通车
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPromotion(@Valid PromotionSaveReqVO createReqVO);

    /**
     * 更新b2b-P4P外贸直通车
     *
     * @param updateReqVO 更新信息
     */
    void updatePromotion(@Valid List<PromotionSaveReqVO> updateReqVO);

    /**
     * 删除b2b-P4P外贸直通车
     *
     * @param id 编号
     */
    void deletePromotion(Long id);

    /**
     * 获得b2b-P4P外贸直通车
     *
     * @param id 编号
     * @return b2b-P4P外贸直通车
     */
    List<PromotionProductDO>  getPromotion(Long id, String Integer, String productName);

    /**
     * 获得b2b-P4P外贸直通车分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-P4P外贸直通车分页
     */
    PageResult<PromotionDO> getPromotionPage(PromotionPageReqVO pageReqVO);


}