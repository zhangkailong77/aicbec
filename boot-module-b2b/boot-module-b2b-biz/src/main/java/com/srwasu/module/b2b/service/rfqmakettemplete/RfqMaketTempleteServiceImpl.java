package com.srwasu.module.b2b.service.rfqmakettemplete;

import org.springframework.stereotype.Service;

import org.springframework.validation.annotation.Validated;

import com.srwasu.module.b2b.controller.admin.rfqmakettemplete.vo.*;
import com.srwasu.module.b2b.dal.dataobject.rfqmakettemplete.RfqMaketTempleteDO;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.util.object.BeanUtils;

import com.srwasu.module.b2b.dal.mysql.rfqmakettemplete.RfqMaketTempleteMapper;

import javax.annotation.Resource;

import static com.srwasu.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.srwasu.module.b2b.enums.ErrorCodeConstants.*;

/**
 * b2b-rfq市场模板 Service 实现类
 *
 * @author BOOT源码
 */
@Service
@Validated
public class RfqMaketTempleteServiceImpl implements RfqMaketTempleteService {

    @Resource
    private RfqMaketTempleteMapper rfqMaketTempleteMapper;

    @Override
    public Long createRfqMaketTemplete(RfqMaketTempleteSaveReqVO createReqVO) {
        // 插入
        RfqMaketTempleteDO rfqMaketTemplete = BeanUtils.toBean(createReqVO, RfqMaketTempleteDO.class);
        rfqMaketTempleteMapper.insert(rfqMaketTemplete);
        // 返回
        return rfqMaketTemplete.getId();
    }

    @Override
    public void updateRfqMaketTemplete(RfqMaketTempleteSaveReqVO updateReqVO) {
        // 校验存在
        validateRfqMaketTempleteExists(updateReqVO.getId());
        // 更新
        RfqMaketTempleteDO updateObj = BeanUtils.toBean(updateReqVO, RfqMaketTempleteDO.class);
        rfqMaketTempleteMapper.updateById(updateObj);
    }

    @Override
    public void deleteRfqMaketTemplete(Long id) {
        // 校验存在
        validateRfqMaketTempleteExists(id);
        // 删除
        rfqMaketTempleteMapper.deleteById(id);
    }

    private void validateRfqMaketTempleteExists(Long id) {
        if (rfqMaketTempleteMapper.selectById(id) == null) {
            throw exception(B2B_RFQ_MAKET_TEMPLETE_NOT_EXISTS);
        }
    }

    @Override
    public RfqMaketTempleteDO getRfqMaketTemplete(Long id) {
        return rfqMaketTempleteMapper.selectById(id);
    }

    @Override
    public PageResult<RfqMaketTempleteDO> getRfqMaketTempletePage(RfqMaketTempletePageReqVO pageReqVO) {
        return rfqMaketTempleteMapper.selectPage(pageReqVO);
    }

}