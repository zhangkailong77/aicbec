package com.srwasu.module.amazon.service.freighttemplatecarrier;

import java.util.*;
import javax.validation.Valid;

import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.*;
import com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier.FreightTemplateCarrierDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;

/**
 * 运费模板承运商 Service 接口
 *
 * @author BOOT源码
 */
public interface FreightTemplateCarrierService {

    /**
     * 创建运费模板承运商
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createFreightTemplateCarrier(@Valid FreightTemplateCarrierSaveReqVO createReqVO);

    /**
     * 更新运费模板承运商
     *
     * @param updateReqVO 更新信息
     */
    void updateFreightTemplateCarrier(@Valid FreightTemplateCarrierSaveReqVO updateReqVO);

    /**
     * 删除运费模板承运商
     *
     * @param id 编号
     */
    void deleteFreightTemplateCarrier(Integer id);

    /**
     * 获得运费模板承运商
     *
     * @param id 编号
     * @return 运费模板承运商
     */
    FreightTemplateCarrierDO getFreightTemplateCarrier(Integer id);

    /**
     * 获得运费模板承运商分页
     *
     * @param pageReqVO 分页查询
     * @return 运费模板承运商分页
     */
    PageResult<FreightTemplateCarrierDO> getFreightTemplateCarrierPage(FreightTemplateCarrierPageReqVO pageReqVO);

}
