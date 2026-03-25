package com.srwasu.module.lazada.service.wholesaleprice;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePricePageReqVO;
import com.srwasu.module.lazada.controller.admin.wholesaleprice.vo.WholesalePriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.wholesaleprice.LazadaWholesalePriceDO;

import javax.validation.Valid;

/**
 * lazada批发价格 Service 接口
 */
public interface LazadaWholesalePriceService {

    /**
     * 创建lazada批发价格
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWholesalePrice(@Valid WholesalePriceSaveReqVO createReqVO);

    /**
     * 更新lazada批发价格
     *
     * @param updateReqVO 更新信息
     */
    void updateWholesalePrice(@Valid WholesalePriceSaveReqVO updateReqVO);

    /**
     * 删除lazada批发价格
     *
     * @param id 编号
     */
    void deleteWholesalePrice(Long id);

    /**
     * 获得lazada批发价格
     *
     * @param id 编号
     * @return lazada批发价格
     */
    LazadaWholesalePriceDO getWholesalePrice(Long id);

    /**
     * 获得lazada批发价格分页
     *
     * @param pageReqVO 分页查询
     * @return lazada批发价格分页
     */
    PageResult<LazadaWholesalePriceDO> getWholesalePricePage(WholesalePricePageReqVO pageReqVO);
}
