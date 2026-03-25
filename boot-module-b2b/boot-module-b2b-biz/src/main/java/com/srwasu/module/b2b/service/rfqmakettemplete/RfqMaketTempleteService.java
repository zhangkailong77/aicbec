package com.srwasu.module.b2b.service.rfqmakettemplete;

import com.srwasu.module.b2b.controller.admin.rfqmakettemplete.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmakettemplete.RfqMaketTempleteDO;
import com.srwasu.framework.common.pojo.PageResult;

import javax.validation.Valid;

/**
 * b2b-rfq市场模板 Service 接口
 *
 * @author BOOT源码
 */
public interface RfqMaketTempleteService {

    /**
     * 创建b2b-rfq市场模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRfqMaketTemplete(@Valid RfqMaketTempleteSaveReqVO createReqVO);

    /**
     * 更新b2b-rfq市场模板
     *
     * @param updateReqVO 更新信息
     */
    void updateRfqMaketTemplete(@Valid RfqMaketTempleteSaveReqVO updateReqVO);

    /**
     * 删除b2b-rfq市场模板
     *
     * @param id 编号
     */
    void deleteRfqMaketTemplete(Long id);

    /**
     * 获得b2b-rfq市场模板
     *
     * @param id 编号
     * @return b2b-rfq市场模板
     */
    RfqMaketTempleteDO getRfqMaketTemplete(Long id);

    /**
     * 获得b2b-rfq市场模板分页
     *
     * @param pageReqVO 分页查询
     * @return b2b-rfq市场模板分页
     */
    PageResult<RfqMaketTempleteDO> getRfqMaketTempletePage(RfqMaketTempletePageReqVO pageReqVO);

}