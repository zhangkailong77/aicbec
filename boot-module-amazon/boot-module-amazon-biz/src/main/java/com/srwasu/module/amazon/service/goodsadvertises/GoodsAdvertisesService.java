package com.srwasu.module.amazon.service.goodsadvertises;

import java.util.*;
import javax.validation.Valid;

import com.srwasu.module.amazon.controller.admin.goodsadvertises.vo.*;
import com.srwasu.module.amazon.dal.dataobject.goodsadvertises.GoodsAdvertisesDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 广告_商品关联 Service 接口
 *
 * @author BOOT源码
 */
public interface GoodsAdvertisesService {

    /**
     * 创建广告_商品关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createGoodsAdvertises(@Valid GoodsAdvertisesSaveReqVO createReqVO);

    /**
     * 更新广告_商品关联
     *
     * @param updateReqVO 更新信息
     */
    void updateGoodsAdvertises(@Valid GoodsAdvertisesSaveReqVO updateReqVO);

    /**
     * 删除广告_商品关联
     *
     * @param id 编号
     */
    void deleteGoodsAdvertises(Integer id);

    /**
     * 获得广告_商品关联
     *
     * @param id 编号
     * @return 广告_商品关联
     */
    GoodsAdvertisesDO getGoodsAdvertises(Integer id);

    /**
     * 获得广告_商品关联分页
     *
     * @param pageReqVO 分页查询
     * @return 广告_商品关联分页
     */
    PageResult<GoodsAdvertisesDO> getGoodsAdvertisesPage(GoodsAdvertisesPageReqVO pageReqVO);

}
