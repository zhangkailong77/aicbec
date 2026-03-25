package com.srwasu.module.amazon.service.goods;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsPageReqVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsRespVO;
import com.srwasu.module.amazon.controller.admin.goods.vo.GoodsSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.goods.GoodsDO;

import javax.validation.Valid;

/**
 * 亚马逊库存商品 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsService {

    /**
     * 创建亚马逊库存商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGoods(@Valid GoodsSaveReqVO createReqVO);

    /**
     * 更新亚马逊库存商品
     *
     * @param updateReqVO 更新信息
     */
    void updateGoods(@Valid GoodsSaveReqVO updateReqVO);
    void updateAgreement(Long id);

    /**
     * 删除亚马逊库存商品
     *
     * @param id 编号
     */
    void deleteGoods(Long id);
    void deleteGoodsIds(Long[] ids);

    /**
     * 获得亚马逊库存商品
     *
     * @param id 编号
     * @return 亚马逊库存商品
     */
    GoodsRespVO getGoods(Long id);

    /**
     * 获得亚马逊库存商品分页
     *
     * @param pageReqVO 分页查询
     * @return 亚马逊库存商品分页
     */
    PageResult<GoodsRespVO> getGoodsPage(GoodsPageReqVO pageReqVO);

    /**
     * 获得(除了当前id，并是自己配送)亚马逊库存商品分页
     *
     * @param pageReqVO 分页查询
     * @return 获得(除了当前id，并是自己配送)亚马逊库存商品分页
     */
    PageResult<GoodsRespVO> getPageExceptId(GoodsPageReqVO pageReqVO);

    PageResult<GoodsRespVO> getPageIds(Long[] ids);

}
