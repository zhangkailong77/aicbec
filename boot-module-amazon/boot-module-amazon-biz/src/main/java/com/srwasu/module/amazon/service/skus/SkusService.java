package com.srwasu.module.amazon.service.skus;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusPageReqVO;
import com.srwasu.module.amazon.controller.admin.skus.vo.SkusSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.skus.SkusDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 商品规格 Service 接口
 *
 * @author BOOT源码
 */
public interface SkusService {

    /**
     * 创建商品规格
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSkus(@Valid SkusSaveReqVO createReqVO);
    /**
     * 批量创建商品规格
     *
     * @param createReqVO 创建信息列表
     * @return 编号
     */
    Boolean createSkusList(@Valid List<SkusSaveReqVO> createReqVO);

    /**
     * 根据商品id删除原有规格列表
     *
     * @param goodsId 商品id
     * @return 编号
     */
    Boolean deleteSkusList(Integer goodsId);

    /**
     * 更新商品规格
     *
     * @param updateReqVO 更新信息
     */
    void updateSkus(@Valid SkusSaveReqVO updateReqVO);

    /**
     * 删除商品规格
     *
     * @param id 编号
     */
    void deleteSkus(Integer id);

    /**
     * 获得商品规格
     *
     * @param id 编号
     * @return 商品规格
     */
    SkusDO getSkus(Integer id);

    /**
     * 获得商品规格分页
     *
     * @param pageReqVO 分页查询
     * @return 商品规格分页
     */
    PageResult<SkusDO> getSkusPage(SkusPageReqVO pageReqVO);

}
