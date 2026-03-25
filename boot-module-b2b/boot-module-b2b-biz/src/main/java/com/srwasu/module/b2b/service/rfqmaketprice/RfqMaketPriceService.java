package com.srwasu.module.b2b.service.rfqmaketprice;

import com.srwasu.module.b2b.controller.admin.rfqmaketprice.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmaketprice.RfqMaketPriceDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;
import java.util.List;

/**
 * b2b-rfq市场报价价格信息 Service 接口
 *
 * @author BOOT源码
 */
public interface RfqMaketPriceService {

    /**
     * 创建b2b-rfq市场报价价格信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createRfqMaketPrice(@Valid List<RfqMaketPriceSaveReqVO> createReqVO);

    /**
     * 更新b2b-rfq市场报价价格信息
     *
     * @param updateReqVO 更新信息
     */
    void updateRfqMaketPrice(@Valid List<RfqMaketPriceSaveReqVO> updateReqVO);

    /**
     * 删除b2b-rfq市场报价价格信息
     *
     * @param id 编号
     */
    void deleteRfqMaketPrice(Long id);

    /**
     * 获得b2b-rfq市场报价价格信息
     *
     * @param id 编号
     * @return b2b-rfq市场报价价格信息
     */
    List<RfqMaketPriceDO> getRfqMaketPrice(String id);

    /**
     * 获得b2b-rfq市场报价价格信息分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-rfq市场报价价格信息分页
     */
    PageResult<RfqMaketPriceDO> getRfqMaketPricePage(RfqMaketPricePageReqVO pageReqVO);

}