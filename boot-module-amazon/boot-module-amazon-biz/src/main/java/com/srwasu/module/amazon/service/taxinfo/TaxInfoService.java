package com.srwasu.module.amazon.service.taxinfo;

import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoPageReqVO;
import com.srwasu.module.amazon.controller.admin.taxinfo.vo.TaxInfoSaveReqVO;
import com.srwasu.module.amazon.dal.dataobject.taxinfo.TaxInfoDO;

import javax.validation.Valid;
import java.time.LocalDateTime;

/**
 * 税务信息 Service 接口
 *
 * @author BOOT源码
 */
public interface TaxInfoService {

    /**
     * 计算税务信息分数
     * @param sellerId
     * @param startTime
     * @param endTime
     * @return {@link Integer}
     */
    Integer getTS(Integer sellerId, LocalDateTime startTime,LocalDateTime endTime);
    /**
     * 创建税务信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createTaxInfo(@Valid TaxInfoSaveReqVO createReqVO);

    /**
     * 更新税务信息
     *
     * @param updateReqVO 更新信息
     */
    void updateTaxInfo(@Valid TaxInfoSaveReqVO updateReqVO);

    /**
     * 删除税务信息
     *
     * @param id 编号
     */
    void deleteTaxInfo(Integer id);

    /**
     * 获得税务信息
     *
     * @param id 编号
     * @return 税务信息
     */
    TaxInfoDO getTaxInfo(Integer id);

    /**
     * 获得税务信息分页
     *
     * @param pageReqVO 分页查询
     * @return 税务信息分页
     */
    PageResult<TaxInfoDO> getTaxInfoPage(TaxInfoPageReqVO pageReqVO);

}
