package com.srwasu.module.aliexpress.service.goods;

import com.srwasu.module.aliexpress.controller.admin.goods.vo.*;
import com.srwasu.module.aliexpress.dal.dataobject.goods.AliExpGoodsDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 速卖通-商品 Service 接口
 *
 * @author BOOT源码
 */
public interface AliExpGoodsService {

    /**
     * 创建速卖通-商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoods(@Valid AliExpGoodsSaveReqVO createReqVO);

    /**
     * 更新速卖通-商品
     *
     * @param updateReqVO 更新信息
     */
    void updateGoods(@Valid AliExpGoodsSaveReqVO updateReqVO);

    /**
     * 删除速卖通-商品
     *
     * @param id 编号
     */
    void deleteGoods(Long id);

    /**
     * 获得速卖通-商品
     *
     * @param id 编号
     * @return 速卖通-商品
     */
    AliExpGoodsDetailsVO getGoods(Long id);

    /**
     * 获得速卖通-商品分页
     *
     * @param pageReqVO 分页查询
     * @return 速卖通-商品分页
     */
    PageResult<AliExpGoodsRespVO> getGoodsPage(GoodsPageReqVO pageReqVO);

    Boolean productOnOffShelf(String id, String status);

    Boolean productWindowRecommend(String id, String status);

    Boolean batchDeleted(List<String> ids);
}