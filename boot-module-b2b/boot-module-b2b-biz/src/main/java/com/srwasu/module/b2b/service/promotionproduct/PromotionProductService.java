package com.srwasu.module.b2b.service.promotionproduct;

import java.util.*;
import javax.validation.Valid;
import com.srwasu.module.b2b.controller.admin.promotionproduct.vo.*;
import com.srwasu.module.b2b.dal.dataobject.promotionproduct.PromotionProductDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * b2b-外贸直通车-产品 Service 接口
 *
 * @author BOOT源码
 */
public interface PromotionProductService {

    /**
     * 创建b2b-外贸直通车-产品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPromotionProduct(@Valid List<PromotionProductSaveReqVO> createReqVO);

    /**
     * 更新b2b-外贸直通车-产品
     *
     * @param updateReqVO 更新信息
     */
    void updatePromotionProduct(@Valid List<PromotionProductSaveReqVO> updateReqVO);

    /**
     * 删除b2b-外贸直通车-产品
     *
     * @param id 编号
     */
    void deletePromotionProduct(String id);

    /**
     * 获得b2b-外贸直通车-产品
     *
     * @param id 编号
     * @return b2b-外贸直通车-产品
     */
    PromotionProductDO getPromotionProduct(Long id);

    /**
     * 获得b2b-外贸直通车-产品分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-外贸直通车-产品分页
     */
    PageResult<PromotionProductDO> getPromotionProductPage(PromotionProductPageReqVO pageReqVO);

}