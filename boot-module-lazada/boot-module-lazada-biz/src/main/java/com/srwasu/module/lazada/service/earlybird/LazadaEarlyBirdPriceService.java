package com.srwasu.module.lazada.service.earlybird;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPricePageReqVO;
import com.srwasu.module.lazada.controller.admin.earlybird.vo.EarlyBirdPriceSaveReqVO;
import com.srwasu.module.lazada.dal.dataobject.earlybird.LazadaEarlyBirdPriceDO;

import java.util.List;

public interface LazadaEarlyBirdPriceService {

    /**
     * 创建早鸟价活动
     *
     * @param createReqVO 创建信息
     * @return 早鸟价活动的编号
     */
    List<Long> createEarlyBirdPrice(EarlyBirdPriceSaveReqVO createReqVO);

    /**
     * 更新早鸟价活动
     *
     * @param updateReqVO 更新信息
     */
    void updateEarlyBirdPrice(EarlyBirdPriceSaveReqVO updateReqVO);

    /**
     * 删除早鸟价活动
     *
     * @param id 活动编号
     */
    void deleteEarlyBirdPrice(Long id);

    /**
     * 获得早鸟价活动
     *
     * @param id 活动编号
     * @return 早鸟价活动
     */
    LazadaEarlyBirdPriceDO getEarlyBirdPrice(Long id);

    /**
     * 获得早鸟价活动分页
     *
     * @param reqVO 分页请求
     * @return 早鸟价活动分页
     */
    PageResult<LazadaEarlyBirdPriceDO> getEarlyBirdPricePage(EarlyBirdPricePageReqVO reqVO);
}
