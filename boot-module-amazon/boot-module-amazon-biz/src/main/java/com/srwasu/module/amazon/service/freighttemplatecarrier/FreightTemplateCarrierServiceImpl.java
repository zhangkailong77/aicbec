package com.srwasu.module.amazon.service.freighttemplatecarrier;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.*;
import com.srwasu.module.amazon.dal.dataobject.freighttemplatecarrier.FreightTemplateCarrierDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.amazon.dal.mysql.freighttemplatecarrier.FreightTemplateCarrierMapper;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.amazon.enums.ErrorCodeConstants.*;

/**
 * 运费模板承运商 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class FreightTemplateCarrierServiceImpl implements FreightTemplateCarrierService {

    @Resource
    private FreightTemplateCarrierMapper freightTemplateCarrierMapper;

    @Override
    public Integer createFreightTemplateCarrier(FreightTemplateCarrierSaveReqVO createReqVO) {
        // 插入
        FreightTemplateCarrierDO freightTemplateCarrier = BeanUtils.toBean(createReqVO, FreightTemplateCarrierDO.class);
        freightTemplateCarrierMapper.insert(freightTemplateCarrier);
        // 返回
        return freightTemplateCarrier.getId();
    }

    @Override
    public void updateFreightTemplateCarrier(FreightTemplateCarrierSaveReqVO updateReqVO) {
        // 校验存在
        validateFreightTemplateCarrierExists(updateReqVO.getId());
        // 更新
        FreightTemplateCarrierDO updateObj = BeanUtils.toBean(updateReqVO, FreightTemplateCarrierDO.class);
        freightTemplateCarrierMapper.updateById(updateObj);
    }

    @Override
    public void deleteFreightTemplateCarrier(Integer id) {
        // 校验存在
        validateFreightTemplateCarrierExists(id);
        // 删除
        freightTemplateCarrierMapper.deleteById(id);
    }

    private void validateFreightTemplateCarrierExists(Integer id) {
        if (freightTemplateCarrierMapper.selectById(id) == null) {
            throw exception(FREIGHT_TEMPLATE_CARRIER_NOT_EXISTS);
        }
    }

    @Override
    public FreightTemplateCarrierDO getFreightTemplateCarrier(Integer id) {
        // 校验存在
        validateFreightTemplateCarrierExists(id);
        return freightTemplateCarrierMapper.selectById(id);
    }

    @Override
    public PageResult<FreightTemplateCarrierDO> getFreightTemplateCarrierPage(FreightTemplateCarrierPageReqVO pageReqVO) {
        return freightTemplateCarrierMapper.selectPage(pageReqVO);
    }

}
